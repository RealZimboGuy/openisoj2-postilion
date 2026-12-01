package org.bitbucket.openisoj2.postilion;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.bitbucket.openisoj2.core.AMessage;
import org.bitbucket.openisoj2.core.Field;
import org.bitbucket.openisoj2.core.FieldDescriptor;
import org.bitbucket.openisoj2.core.IField;
import org.bitbucket.openisoj2.core.IFieldDescriptor;
import org.bitbucket.openisoj2.core.Template;
import org.bitbucket.openisoj2.core.exceptions.UnknownFieldException;
import org.bitbucket.openisoj2.core.fieldvalidator.FieldValidators;
import org.bitbucket.openisoj2.core.formatter.BinaryFormatter;
import org.bitbucket.openisoj2.core.lengthformatters.ILengthFormatter;
import org.bitbucket.openisoj2.core.lengthformatters.VariableLengthFormatter;
import org.bitbucket.openisoj2.postilion.Iso8583Postilion.PrivateBits;
import org.bitbucket.openisoj2.postilion.fields.CardAcceptorAdditionalData;
import org.bitbucket.openisoj2.postilion.structdata.StructuredData;

public class PostilionPrivateFields extends AMessage
{

	private static Template	_postilionPrivTemplate;

	private static final String	NEW_LINE	= System.getProperty("line.separator");

	// structured data keys whose value is itself in the structured data format
	private static final Set<String>	NESTED_KEYS	= new HashSet<String>(Arrays.asList(
			"Postilion:TM", "Postilion:MetaData", "Postilion:Token:Transaction",
			"Postilion:Token:Card"));

	public PostilionPrivateFields()
	{
		super(_postilionPrivTemplate);
	}

	@Override
	protected IField createField(int field) throws UnknownFieldException
	{
		if (template.containsKey(field))
			return new Field(field, template.get(field));

		throw new UnknownFieldException(Integer.toString(field));
	}

	@Override
	protected String toString(int field, String prefix) throws Exception
	{
		return displayField(field, prefix + "   ");
	}

	/**
	 * @return true if at least one private field is set
	 */
	boolean hasFields()
	{
		for (Integer field : template.keySet())
			if (isFieldSet(field))
				return true;
		return false;
	}

	/**
	 * Builds the display lines for every private field that is set, one field
	 * per line, each line starting with the given prefix.
	 */
	String display(String prefix)
	{
		StringBuilder sb = new StringBuilder();
		for (Integer field : new TreeSet<Integer>(template.keySet()))
		{
			if (!isFieldSet(field))
				continue;
			if (sb.length() > 0)
				sb.append(NEW_LINE);
			sb.append(displayField(field, prefix));
		}
		return sb.toString();
	}

	private String displayField(int field, String prefix)
	{
		IFieldDescriptor descriptor = template.get(field);
		String value = get(field);
		if (value == null)
			value = "";

		ILengthFormatter lengthFormatter = descriptor.getLengthFormatter();
		int lengthOfLength = lengthFormatter.getLengthOfLengthIndicator();
		String lengthType = lengthOfLength > 0 ? "L" + lengthOfLength + "Var"
				: "Fixed";
		// binary fields hold their value as a hex string, two characters a byte
		boolean binary = descriptor.getFormatter() instanceof BinaryFormatter;
		int length = binary ? (value.length() + 1) / 2 : value.length();

		StringBuilder sb = new StringBuilder();
		sb.append(prefix);
		sb.append("[");
		sb.append(padRight(lengthType, 7));
		sb.append(padRight(descriptor.getValidator().getDescription(), 4));
		sb.append(" ");
		sb.append(padLeft(lengthFormatter.getMaxLength(), 8, ' '));
		sb.append(" ");
		sb.append(padLeft(Integer.toString(length), 3, '0'));
		sb.append("] 127.");
		sb.append(padLeft(Integer.toString(field), 3, '0'));

		if (field == PrivateBits._022_STRUCTURED_DATA
				|| field == PrivateBits._040_TRANSACTION_REFERENCE)
		{
			StructuredData data = parseKeyValues(value);
			if (data != null)
			{
				appendEntries(sb, data, prefix + "   ", 0);
				return sb.toString();
			}
		}

		if (field == PrivateBits._049_CARD_ACCEPTOR_ADDITIONAL_DATA)
		{
			try
			{
				String subfields = new CardAcceptorAdditionalData(value)
						.describe(prefix + "   ");
				if (subfields.length() > 0)
					return sb.append(NEW_LINE).append(escape(subfields))
							.toString();
			}
			catch (Exception ex)
			{
				// not in the bitmap layout, show the value as it is
			}
		}

		sb.append(" [").append(escape(value)).append("]");
		return sb.toString();
	}

	private static void appendEntries(StringBuilder sb, StructuredData data,
			String indent, int depth)
	{
		for (Map.Entry<String, String> entry : data.entrySet())
		{
			String key = entry.getKey();
			String value = entry.getValue();
			sb.append(NEW_LINE).append(indent).append("[").append(escape(key))
					.append("]");

			if (depth < 3 && value.length() > 0 && NESTED_KEYS.contains(key))
			{
				StructuredData nested = parseKeyValues(value);
				if (nested != null)
				{
					appendEntries(sb, nested, indent + "   ", depth + 1);
					continue;
				}
			}
			sb.append(" = [").append(escape(value)).append("]");
		}
	}

	/**
	 * @return the parsed key/value pairs, or null if the value is not in the
	 *         structured data format
	 */
	private static StructuredData parseKeyValues(String value)
	{
		try
		{
			StructuredData data = new StructuredData();
			data.unpack(value);
			return data;
		}
		catch (Exception ex)
		{
			return null;
		}
	}

	/**
	 * Replaces control characters, other than line breaks and tabs, so that
	 * binary content cannot corrupt a log line.
	 */
	private static String escape(String value)
	{
		StringBuilder sb = null;
		for (int i = 0; i < value.length(); i++)
		{
			char c = value.charAt(i);
			boolean control = (c < 0x20 && c != '\n' && c != '\r' && c != '\t')
					|| c == 0x7f;
			if (control && sb == null)
				sb = new StringBuilder(value.substring(0, i));
			if (sb == null)
				continue;
			if (control)
				sb.append("\\x").append(padLeft(Integer.toHexString(c).toUpperCase(), 2, '0'));
			else
				sb.append(c);
		}
		return sb == null ? value : sb.toString();
	}

	private static String padRight(String value, int width)
	{
		StringBuilder sb = new StringBuilder(value);
		while (sb.length() < width)
			sb.append(' ');
		return sb.toString();
	}

	private static String padLeft(String value, int width, char pad)
	{
		StringBuilder sb = new StringBuilder();
		for (int i = value.length(); i < width; i++)
			sb.append(pad);
		return sb.append(value).toString();
	}

	static
	{
		try
		{
			_postilionPrivTemplate = new Template();

			_postilionPrivTemplate.put(
					PrivateBits._002_SWITCH_KEY,
					PostilionFieldDescriptor.getAsciiVar(2, 32,
							FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._003_ROUTING_INF0,
							FieldDescriptor.getAsciiFixed(48,
									FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._004_POS_DATA,
							FieldDescriptor.getAsciiFixed(22,
									FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._005_SERVICE_STATION_DATA,
							FieldDescriptor.getAsciiFixed(73,
									FieldValidators.getAns()));
			_postilionPrivTemplate.put(PrivateBits._006_AUTH_PROFILE,
					FieldDescriptor.getAsciiFixed(2, FieldValidators.getAn()));
			_postilionPrivTemplate
					.put(PrivateBits._007_CHECK_DATA,
							FieldDescriptor.getAsciiVar(2, 70,
									FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._008_RETENTION_DATA,
					FieldDescriptor.getAsciiVar(3, 999,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._009_ADDITIONAL_NODE_DATA,
					FieldDescriptor.getAsciiVar(3, 999,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(PrivateBits._010_CVV2,
					FieldDescriptor.getAsciiAlphaNumeric(3));
			_postilionPrivTemplate
					.put(PrivateBits._011_ORIGINAL_KEY,
							FieldDescriptor.getAsciiVar(2, 32,
									FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._012_TERMINAL_OWNER,
							FieldDescriptor.getAsciiVar(2, 25,
									FieldValidators.getAns()));
			_postilionPrivTemplate.put(PrivateBits._013_POS_GEO_DATA,
					FieldDescriptor.getAsciiAns(17));
			_postilionPrivTemplate.put(PrivateBits._014_SPONSER_BANK,
					FieldDescriptor.getAsciiAns(8));
			_postilionPrivTemplate.put(
					PrivateBits._015_ADDRESS_VERIFICATION_DATA, FieldDescriptor
							.getAsciiVar(2, 29, FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._016_ADDRESS_VERIFICATION_RESULT,
					FieldDescriptor.getAsciiFixed(1, FieldValidators.getA()));
			_postilionPrivTemplate
					.put(PrivateBits._017_CARDHOLDER_INFO,
							FieldDescriptor.getAsciiVar(2, 50,
									FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._018_VALIDATION_DATA,
							FieldDescriptor.getAsciiVar(2, 50,
									FieldValidators.getAns()));
			_postilionPrivTemplate.put(PrivateBits._019_BANK_DETAILS,
					FieldDescriptor.getAsciiAns(31));
			_postilionPrivTemplate.put(
					PrivateBits._020_OTIGINATOR_AUTH_DATE_SETTLE,
					FieldDescriptor.getAsciiNumeric(8));
			_postilionPrivTemplate.put(PrivateBits._021_RECORD_IDENTIFICATION,
					FieldDescriptor.getAsciiVar(2, 12,
							FieldValidators.getAns()));
			// the length indicator counts bytes, so values that hold
			// multi-byte characters are not truncated, and data longer than
			// 99999 bytes uses the extended length format
			_postilionPrivTemplate.put(
					PrivateBits._022_STRUCTURED_DATA,
					new StructuredDataFieldDescriptor(
							StructuredData.DEFAULT_CHARSET));
			_postilionPrivTemplate.put(PrivateBits._023_PAYEE_NAME_ADDRESS,
					FieldDescriptor.getAsciiAns(253));
			_postilionPrivTemplate
					.put(PrivateBits._024_PAYEE_REFERENCE,
							FieldDescriptor.getAsciiVar(2, 28,
									FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._025_ICC_DATA,
					FieldDescriptor.getAsciiVar(4, 9999,
							FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._026_ORIGINAL_NODE,
							FieldDescriptor.getAsciiVar(2, 20,
									FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._027_CARD_VERIFICATION_RESULT,
					FieldDescriptor.getAsciiAns(1));
			_postilionPrivTemplate.put(PrivateBits._028_AMERICAN_EXP_CARD_ID,
					FieldDescriptor.getAsciiNumeric(4));
			_postilionPrivTemplate.put(PrivateBits._029_3D_SECURE_DATA,
					FieldDescriptor.getBinaryFixed(40));
			_postilionPrivTemplate.put(PrivateBits._030_3D_SECURE_RESULT,
					FieldDescriptor.getAsciiAns(1));
			_postilionPrivTemplate
					.put(PrivateBits._031_ISSUER_NETWORK_ID,
							FieldDescriptor.getAsciiVar(2, 11,
									FieldValidators.getAns()));
			// b..33, LLVAR - two length digits followed by binary data
			_postilionPrivTemplate.put(PrivateBits._032_UCAF_DATA,
					new FieldDescriptor(new VariableLengthFormatter(2, 33),
							FieldValidators.getHex(), new BinaryFormatter(),
							null, null));
			_postilionPrivTemplate.put(PrivateBits._033_EXTENDED_TRAN_TYPE,
					FieldDescriptor.getAsciiN(4));
			_postilionPrivTemplate.put(PrivateBits._034_ACC_TYPE_QUALIFIERS,
					FieldDescriptor.getAsciiN(2));
			_postilionPrivTemplate
					.put(PrivateBits._035_ACQUIRER_NETWORK_ID,
							FieldDescriptor.getAsciiVar(2, 11,
									FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._036_CUSTOMER_ID,
							FieldDescriptor.getAsciiVar(2, 25,
									FieldValidators.getAns()));
			_postilionPrivTemplate.put(PrivateBits._037_EXTENDED_RSP_CODE,
					FieldDescriptor.getAsciiAlphaNumeric(4));
			_postilionPrivTemplate
					.put(PrivateBits._038_ADDITIONAL_POS_DATA_CODE,
							FieldDescriptor.getAsciiVar(2, 99,
									FieldValidators.getAn()));
			_postilionPrivTemplate.put(PrivateBits._039_ORIGINAL_RSP_CODE,
					FieldDescriptor.getAsciiAlphaNumeric(2));
			_postilionPrivTemplate.put(
					PrivateBits._040_TRANSACTION_REFERENCE,
					FieldDescriptor.getAsciiVar(3, 512,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._041_ORIGINATING_REMOTE_ADDRESS,
					FieldDescriptor.getAsciiVar(2, 99,
							FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._042_TRANSACTION_NUMBER,
							FieldDescriptor.getAsciiVar(2, 20,
									FieldValidators.getN()));
			_postilionPrivTemplate
					.put(PrivateBits._043_ROUTING_NETWORK_ID,
							FieldDescriptor.getAsciiN(4));

			_postilionPrivTemplate.put(
					PrivateBits._044_EXTENDED_CARD_ACC_TERM_ID,
					FieldDescriptor.getAsciiVar(2, 25,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._045_EXTENDED_CARD_ACC_ID_CODE,
					FieldDescriptor.getAsciiVar(2, 25,
							FieldValidators.getAns()));
			_postilionPrivTemplate
					.put(PrivateBits._046_ORIGINAL_CARD_ACC_TERM_ID,
							FieldDescriptor.getAsciiAns(8));
			_postilionPrivTemplate
					.put(PrivateBits._047_ORIGINAL_CARD_ACC_ID_CODE,
							FieldDescriptor.getAsciiAns(15));
			_postilionPrivTemplate.put(
					PrivateBits._048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE,
					FieldDescriptor.getAsciiVar(3, 99,
							FieldValidators.getAn()));

			_postilionPrivTemplate.put(PrivateBits._049_CARD_ACCEPTOR_ADDITIONAL_DATA,
					new FieldDescriptor(new VariableLengthFormatter(3, 999),
							FieldValidators.getNone(), new AsciiFormatter(
							"windows-1256"), null, null));

			_postilionPrivTemplate.put(
					PrivateBits._050_CARD_APPLICATION_PROFILE,
					FieldDescriptor.getAsciiVar(2, 35,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._051_EXTENDED_AUTHORIZATION_ID_RESPONSE,
					FieldDescriptor.getAsciiVar(2, 8,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._052_ADDITIONAL_TOTALS,
					FieldDescriptor.getAsciiVar(6, 990000,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._053_RECONCILIATION_ID,
					FieldDescriptor.getAsciiVar(2, 35,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._054_CARD_ACCEPTOR_TERMINAL_GROUP_ID,
					FieldDescriptor.getAsciiVar(2, 35,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._055_DESTINATION_CARD_ACCEPTOR_TERMINAL_ID_CODE,
					FieldDescriptor.getAsciiVar(2, 25,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._056_DESTINATION_CARD_ACCEPTOR_ID_CODE,
					FieldDescriptor.getAsciiVar(2, 25,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._057_DESTINATION_ACQUIRING_INST_ID_CODE,
					FieldDescriptor.getAsciiVar(2, 11,
							FieldValidators.getAn()));
			_postilionPrivTemplate.put(
					PrivateBits._058_CORRELATION_ID,
					FieldDescriptor.getAsciiVar(2, 36,
							FieldValidators.getAns()));
			_postilionPrivTemplate.put(
					PrivateBits._059_PAYMENT_TOKEN_IDENTIFIER,
					FieldDescriptor.getAsciiVar(2, 28,
							FieldValidators.getAn()));
			// ans..999, LLLLVAR - a JSON value
			_postilionPrivTemplate.put(
					PrivateBits._060_DISTRIBUTED_CONTEXT,
					FieldDescriptor.getAsciiVar(4, 999,
							FieldValidators.getAns()));
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
			System.exit(1);
		}

	}

	@Override
	protected int unpack(byte[] msg, int startingOffset) throws Exception
	{

		return super.unpack(msg, startingOffset);
	}

	@Override
	protected byte[] toMsg() throws Exception
	{

		return super.toMsg();
	}

}
