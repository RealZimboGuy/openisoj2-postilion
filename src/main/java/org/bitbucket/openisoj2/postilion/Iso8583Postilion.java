package org.bitbucket.openisoj2.postilion;

import java.nio.charset.Charset;
import java.nio.charset.spi.CharsetProvider;

import org.bitbucket.openisoj2.core.FieldDescriptor;
import org.bitbucket.openisoj2.core.IField;
import org.bitbucket.openisoj2.core.IFieldDescriptor;
import org.bitbucket.openisoj2.core.Iso8583;
import org.bitbucket.openisoj2.core.Template;
import org.bitbucket.openisoj2.core.exceptions.UnknownFieldException;
import org.bitbucket.openisoj2.core.fieldvalidator.FieldValidators;
import org.bitbucket.openisoj2.core.formatter.BinaryFormatter;
import org.bitbucket.openisoj2.core.lengthformatters.VariableLengthFormatter;
import org.bitbucket.openisoj2.postilion.fields.*;
import org.bitbucket.openisoj2.postilion.structdata.StructuredData;

public class Iso8583Postilion extends Iso8583
{

	protected PostilionPrivateFields	_postilionPrivateFields;
	private static Template				_template;

	static
	{
		_template = getDefaultTemplate();
		try
		{
			// an..11, LLVAR
			_template.put(Bit._032_ACQUIRING_INST_ID_CODE, FieldDescriptor
					.getAsciiVar(2, 11, FieldValidators.getAn()));
			_template.put(Bit._033_FORWARDING_INT_ID_CODE, FieldDescriptor
					.getAsciiVar(2, 11, FieldValidators.getAn()));
			_template.put(Bit._037_RETRIEVAL_REF_NUM, FieldDescriptor
					.getAsciiFixed(12, FieldValidators.getAnsp()));
			_template.put(Bit._038_AUTH_ID_RESPONSE, FieldDescriptor
					.getAsciiFixed(6, FieldValidators.getAnp()));
			// a3 or n3
			_template.put(Bit._049_TRAN_CURRENCY_CODE, FieldDescriptor
					.getAsciiFixed(3, FieldValidators.getAn()));
			_template.put(Bit._050_SETTLEMENT_CURRENCY_CODE, FieldDescriptor
					.getAsciiFixed(3, FieldValidators.getAn()));
			// an42
			_template.put(Bit._090_ORIGINAL_DATA_ELEMENTS, FieldDescriptor
					.getAsciiFixed(42, FieldValidators.getAn()));
			// ans..99999, LLLLLVAR - carries binary key and PIN block data
			_template.put(Bit._110_ENCRYPTION_DATA,
					new FieldDescriptor(new VariableLengthFormatter(5, 99999),
							FieldValidators.getNone(), new AsciiFormatter(
									"windows-1256"), null, null));
			_template
					.put(Bit._123_POS_DATA_CODE,
							FieldDescriptor.getAsciiVar(3, 15,
									FieldValidators.getAn()));

			_template.put(Bit._127_POSTILION_PRIVATE_BITS,
					new FieldDescriptor(new VariableLengthFormatter(6, 999999),
							FieldValidators.getNone(), new AsciiFormatter(
									"windows-1256"), null, null));

			// _template.put(
			// Bit._127_POSTILION_PRIVATE_BITS,
			// FieldDescriptor.getAsciiVar(6, 999999,
			// FieldValidators.getNone()));
		}
		catch (Exception ex)
		{
			ex.printStackTrace();
			System.exit(1);
		}
	}

	public Iso8583Postilion()
	{
		this(_template);

	}

	public Iso8583Postilion(Template template)
	{
		super(template);
		_postilionPrivateFields = new PostilionPrivateFields();
	}

	public Iso8583Postilion(byte[] data) throws Exception
	{
		this();
		unpack(data, 0);
	}

	public class Bit extends Iso8583.Bit
	{
		public static final int	_110_ENCRYPTION_DATA		= 110;
		public static final int	_123_POS_DATA_CODE			= 123;
		public static final int	_127_POSTILION_PRIVATE_BITS	= 127;
	}

	public class MsgType extends Iso8583.MsgType
	{
		public static final int	_0101_AUTH_REQ_REP				= 0x0101;
		public static final int	_0121_AUTH_ADV_REP				= 0x0121;
		public static final int	_0301_ACQUIRER_FILE_UPDATE_REQ_REP	= 0x0301;
		public static final int	_0321_ACQUIRER_FILE_UPDATE_ADV_REP	= 0x0321;
		public static final int	_0323_ISSUER_FILE_UPDATE_ADV_REP	= 0x0323;
		public static final int	_0401_ACQUIRER_REV_REQ_REP		= 0x0401;
		public static final int	_0501_ACQUIRER_RECONCILE_REQ_REP	= 0x0501;
		public static final int	_0502_ISSUER_RECONCILE_REQ		= 0x0502;
		public static final int	_0503_ISSUER_RECONCILE_REQ_REP	= 0x0503;
		public static final int	_0512_ISSUER_RECONCILE_REQ_RSP	= 0x0512;
		public static final int	_0522_ISSUER_RECONCILE_ADV		= 0x0522;
		public static final int	_0523_ISSUER_RECONCILE_ADV_REP	= 0x0523;
		public static final int	_0532_ISSUER_RECONCILE_ADV_RSP	= 0x0532;
		public static final int	_9120_AUTH_NOTIF				= 0x9120;
		public static final int	_9121_AUTH_NOTIF_REP			= 0x9121;
		public static final int	_9130_AUTH_NOTIF_RSP			= 0x9130;
		public static final int	_9220_TRAN_NOTIF				= 0x9220;
		public static final int	_9221_TRAN_NOTIF_REP			= 0x9221;
		public static final int	_9230_TRAN_NOTIF_RSP			= 0x9230;
		public static final int	_9320_ACQ_FILE_UPDATE_NOTIF		= 0x9320;
		public static final int	_9321_ACQ_FILE_UPDATE_NOTIF_REP	= 0x9321;
		public static final int	_9330_ACQ_FILE_UPDATE_NOTIF_RSP	= 0x9330;
		public static final int	_9420_REVERSAL_NOTIF			= 0x9420;
		public static final int	_9421_REVERSAL_NOTIF_REP		= 0x9421;
		public static final int	_9430_REVERSAL_NOTIF_RSP		= 0x9430;
		public static final int	_9620_ADMIN_NOTIF				= 0x9620;
		public static final int	_9621_ADMIN_NOTIF_REP			= 0x9621;
		public static final int	_9630_ADMIN_NOTIF_RSP			= 0x9630;

	}

	public class PrivateBits
	{
		public static final int	_002_SWITCH_KEY						= 2;
		public static final int	_003_ROUTING_INF0					= 3;
		public static final int	_004_POS_DATA						= 4;
		public static final int	_005_SERVICE_STATION_DATA			= 5;
		public static final int	_006_AUTH_PROFILE					= 6;
		public static final int	_007_CHECK_DATA						= 7;
		public static final int	_008_RETENTION_DATA					= 8;
		public static final int	_009_ADDITIONAL_NODE_DATA			= 9;
		public static final int	_010_CVV2							= 10;
		public static final int	_011_ORIGINAL_KEY					= 11;
		public static final int	_012_TERMINAL_OWNER					= 12;
		public static final int	_013_POS_GEO_DATA					= 13;
		public static final int	_014_SPONSER_BANK					= 14;
		public static final int	_015_ADDRESS_VERIFICATION_DATA		= 15;
		public static final int	_016_ADDRESS_VERIFICATION_RESULT	= 16;
		public static final int	_017_CARDHOLDER_INFO				= 17;
		public static final int	_018_VALIDATION_DATA				= 18;
		public static final int	_019_BANK_DETAILS					= 19;
		public static final int	_020_OTIGINATOR_AUTH_DATE_SETTLE	= 20;
		public static final int	_021_RECORD_IDENTIFICATION			= 21;
		public static final int	_022_STRUCTURED_DATA				= 22;
		public static final int	_023_PAYEE_NAME_ADDRESS				= 23;
		public static final int	_024_PAYEE_REFERENCE				= 24;
		public static final int	_025_ICC_DATA						= 25;
		public static final int	_026_ORIGINAL_NODE					= 26;
		public static final int	_027_CARD_VERIFICATION_RESULT		= 27;
		public static final int	_028_AMERICAN_EXP_CARD_ID			= 28;
		public static final int	_029_3D_SECURE_DATA					= 29;
		public static final int	_030_3D_SECURE_RESULT				= 30;
		public static final int	_031_ISSUER_NETWORK_ID				= 31;
		public static final int	_032_UCAF_DATA						= 32;
		public static final int	_033_EXTENDED_TRAN_TYPE				= 33;
		public static final int	_034_ACC_TYPE_QUALIFIERS			= 34;
		public static final int	_035_ACQUIRER_NETWORK_ID			= 35;
		public static final int	_036_CUSTOMER_ID					= 36;
		public static final int	_037_EXTENDED_RSP_CODE				= 37;
		public static final int	_038_ADDITIONAL_POS_DATA_CODE		= 38;
		public static final int	_039_ORIGINAL_RSP_CODE				= 39;
		public static final int	_040_TRANSACTION_REFERENCE			= 40;
		public static final int	_041_ORIGINATING_REMOTE_ADDRESS		= 41;
		public static final int	_042_TRANSACTION_NUMBER				= 42;
		public static final int	_043_ROUTING_NETWORK_ID				= 43;
		public static final int	_044_EXTENDED_CARD_ACC_TERM_ID		= 44;
		public static final int	_045_EXTENDED_CARD_ACC_ID_CODE		= 45;
		public static final int	_046_ORIGINAL_CARD_ACC_TERM_ID		= 46;
		public static final int	_047_ORIGINAL_CARD_ACC_ID_CODE		= 47;
		public static final int	_048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE		= 48;
		public static final int	_049_CARD_ACCEPTOR_ADDITIONAL_DATA		            = 49;
		public static final int	_050_CARD_APPLICATION_PROFILE		                = 50;
		public static final int	_051_EXTENDED_AUTHORIZATION_ID_RESPONSE		        = 51;
		public static final int	_052_ADDITIONAL_TOTALS		                        = 52;
		public static final int	_053_RECONCILIATION_ID		                        = 53;
		public static final int	_054_CARD_ACCEPTOR_TERMINAL_GROUP_ID		        = 54;
		public static final int	_055_DESTINATION_CARD_ACCEPTOR_TERMINAL_ID_CODE		= 55;
		public static final int	_056_DESTINATION_CARD_ACCEPTOR_ID_CODE		        = 56;
		public static final int	_057_DESTINATION_ACQUIRING_INST_ID_CODE		        = 57;
		public static final int	_058_CORRELATION_ID		                            = 58;
		public static final int	_059_PAYMENT_TOKEN_IDENTIFIER		                = 59;
		public static final int	_060_DISTRIBUTED_CONTEXT		                    = 60;

	}

	@Override
	public int unpack(byte[] msg, int startingOffset) throws Exception
	{
		int offset = super.unpack(msg, startingOffset);
		if (this.isFieldSet(Iso8583Postilion.Bit._127_POSTILION_PRIVATE_BITS))
		{
			String data = this
					.get(Iso8583Postilion.Bit._127_POSTILION_PRIVATE_BITS);
			byte[] privateData = data.getBytes("windows-1256");
			_postilionPrivateFields.unpack(privateData, 0);
		}
		return offset;
	}

	@Override
	public byte[] toMsg() throws Exception
	{

		return toMsg2();

		// System.out.println(Charset.defaultCharset());
		// byte[] privateFields = _postilionPrivateFields.toMsg();
		// System.out.println(asHex(privateFields));
		// BinaryFormatter formatter = new BinaryFormatter();
		// String data = formatter.getString(privateFields);
		//
		// byte[] binString = Utils.fromHexStringToHexData(data);
		// System.out.println(asHex(binString));
		//
		// // byte[] hexData = Utils.fromHexDataToBinData(data.getBytes());
		// // System.out.println(asHex(hexData));
		// IField privField = this.getField(127);
		// String newBinString = new String(binString, "windows-1256");
		// System.out.println(asHex(newBinString.getBytes("windows-1256")));
		// System.out.println(newBinString);
		// privField.setValue(new String(binString, "windows-1256"));
		//
		// return super.toMsg();

		// byte[] privateFields = _postilionPrivateFields.toMsg();
		// this.set(Iso8583Postilion.Bit._127_POSTILION_PRIVATE_BITS, new
		// String(
		// privateFields));
		// String fieldData = super.get(127);
		// System.out.println(asHex(fieldData.getBytes()));
		// byte[] packed = super.toMsg();
		// return packed;
	}

	public byte[] toMsg2() throws Exception
	{
		// field 127 is only sent when it holds at least one private field
		if (!_postilionPrivateFields.hasFields())
		{
			clearField(Bit._127_POSTILION_PRIVATE_BITS);
			return super.toMsg();
		}

		byte[] privateFields = _postilionPrivateFields.toMsg();

		BinaryFormatter binFormatter = new BinaryFormatter();
		String data = binFormatter.getString(privateFields);
		byte[] binData = Utils.fromHexStringToHexData(data);
		IField privField = this.getField(127);
		privField.setValue(new String(binData, "windows-1256"));

		return super.toMsg();

	}

	public static String asHex(byte buf[])
	{
		StringBuffer strbuf = new StringBuffer(buf.length * 2);

		for (int i = 0; i < buf.length; i++)
		{
			if (((int) buf[i] & 0xff) < 0x10)
				strbuf.append("0");
			strbuf.append(Long.toString((int) buf[i] & 0xff, 16));
			strbuf.append(" ");
		}
		return strbuf.toString();
	}

	public boolean isPrivateFieldSet(int privateField)
	{
		return _postilionPrivateFields.isFieldSet(privateField);
	}

	public void clearPrivateField(int privateField)
	{
		_postilionPrivateFields.clearField(privateField);
		if (!_postilionPrivateFields.hasFields())
			clearField(Bit._127_POSTILION_PRIVATE_BITS);
	}

	public void setPrivate(int privateField, String value) throws Exception
	{

		_postilionPrivateFields.set(privateField, value);
		bitmap.setField(Bit._127_POSTILION_PRIVATE_BITS,true);
		// byte[] privateData = _postilionPrivateFields.toMsg();
		// IField privField = this.getField(127);
		// privField.setValue(new String(privateData));
		// set(Iso8583Postilion.Bit._127_POSTILION_PRIVATE_BITS, new String(
		// privateData));
	}

	public String getPrivate(int privateField)
	{
		return _postilionPrivateFields.get(privateField);
	}

	public StructuredData getStructuredData() throws Exception
	{
		if (isPrivateFieldSet(Iso8583Postilion.PrivateBits._022_STRUCTURED_DATA))
		{
			StructuredData data = new StructuredData();
			data.unpack(getPrivate(Iso8583Postilion.PrivateBits._022_STRUCTURED_DATA));
			return data;
		}

		return null;
	}

	public void setStructuredData(StructuredData structuredData)
			throws Exception
	{
		clearPrivateField(Iso8583Postilion.PrivateBits._022_STRUCTURED_DATA);
		String unpacked = structuredData.toMsg();
		setPrivate(Iso8583Postilion.PrivateBits._022_STRUCTURED_DATA, unpacked);
	}

	public OriginalDataElements getOriginalDataElements() throws Exception
	{
		if (isFieldSet(Iso8583.Bit._090_ORIGINAL_DATA_ELEMENTS))
		{
			OriginalDataElements elements = new OriginalDataElements();
			elements.fromMsg(get(Iso8583.Bit._090_ORIGINAL_DATA_ELEMENTS));
			return elements;
		}

		return null;
	}

	public void setOriginalDataElements(
			OriginalDataElements originalDataElements) throws Exception
	{
		clearField(Iso8583.Bit._090_ORIGINAL_DATA_ELEMENTS);
		String unpacked = originalDataElements.toMsg();
		set(Iso8583.Bit._090_ORIGINAL_DATA_ELEMENTS, unpacked);
	}

	/**
	 * @return the subfields of field 127.3, or null if the field is not set
	 */
	public RoutingInformation getRoutingInformation() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._003_ROUTING_INF0))
			return null;
		return new RoutingInformation(getPrivate(PrivateBits._003_ROUTING_INF0));
	}

	public void setRoutingInformation(RoutingInformation routingInformation) throws Exception
	{
		clearPrivateField(PrivateBits._003_ROUTING_INF0);
		setPrivate(PrivateBits._003_ROUTING_INF0, routingInformation.toMsg());
	}

	/**
	 * @return the subfields of field 127.4, or null if the field is not set
	 */
	public PosData getPosData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._004_POS_DATA))
			return null;
		return new PosData(getPrivate(PrivateBits._004_POS_DATA));
	}

	public void setPosData(PosData posData) throws Exception
	{
		clearPrivateField(PrivateBits._004_POS_DATA);
		setPrivate(PrivateBits._004_POS_DATA, posData.toMsg());
	}

	/**
	 * @return the subfields of field 127.5, or null if the field is not set
	 */
	public ServiceStationData getServiceStationData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._005_SERVICE_STATION_DATA))
			return null;
		return new ServiceStationData(getPrivate(PrivateBits._005_SERVICE_STATION_DATA));
	}

	public void setServiceStationData(ServiceStationData serviceStationData) throws Exception
	{
		clearPrivateField(PrivateBits._005_SERVICE_STATION_DATA);
		setPrivate(PrivateBits._005_SERVICE_STATION_DATA, serviceStationData.toMsg());
	}

	/**
	 * @return the subfields of field 127.6, or null if the field is not set
	 */
	public AuthorizationProfile getAuthorizationProfile() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._006_AUTH_PROFILE))
			return null;
		return new AuthorizationProfile(getPrivate(PrivateBits._006_AUTH_PROFILE));
	}

	public void setAuthorizationProfile(AuthorizationProfile authorizationProfile) throws Exception
	{
		clearPrivateField(PrivateBits._006_AUTH_PROFILE);
		setPrivate(PrivateBits._006_AUTH_PROFILE, authorizationProfile.toMsg());
	}

	/**
	 * @return the subfields of field 127.7, or null if the field is not set
	 */
	public CheckData getCheckData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._007_CHECK_DATA))
			return null;
		return new CheckData(getPrivate(PrivateBits._007_CHECK_DATA));
	}

	public void setCheckData(CheckData checkData) throws Exception
	{
		clearPrivateField(PrivateBits._007_CHECK_DATA);
		setPrivate(PrivateBits._007_CHECK_DATA, checkData.toMsg());
	}

	/**
	 * @return the subfields of field 127.13, or null if the field is not set
	 */
	public PosGeographicData getPosGeographicData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._013_POS_GEO_DATA))
			return null;
		return new PosGeographicData(getPrivate(PrivateBits._013_POS_GEO_DATA));
	}

	public void setPosGeographicData(PosGeographicData posGeographicData) throws Exception
	{
		clearPrivateField(PrivateBits._013_POS_GEO_DATA);
		setPrivate(PrivateBits._013_POS_GEO_DATA, posGeographicData.toMsg());
	}

	/**
	 * @return the subfields of field 127.15, or null if the field is not set
	 */
	public AddressVerificationData getAddressVerificationData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._015_ADDRESS_VERIFICATION_DATA))
			return null;
		return new AddressVerificationData(getPrivate(PrivateBits._015_ADDRESS_VERIFICATION_DATA));
	}

	public void setAddressVerificationData(AddressVerificationData addressVerificationData) throws Exception
	{
		clearPrivateField(PrivateBits._015_ADDRESS_VERIFICATION_DATA);
		setPrivate(PrivateBits._015_ADDRESS_VERIFICATION_DATA, addressVerificationData.toMsg());
	}

	/**
	 * @return the subfields of field 127.19, or null if the field is not set
	 */
	public BankDetails getBankDetails() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._019_BANK_DETAILS))
			return null;
		return new BankDetails(getPrivate(PrivateBits._019_BANK_DETAILS));
	}

	public void setBankDetails(BankDetails bankDetails) throws Exception
	{
		clearPrivateField(PrivateBits._019_BANK_DETAILS);
		setPrivate(PrivateBits._019_BANK_DETAILS, bankDetails.toMsg());
	}

	/**
	 * @return the subfields of field 127.23, or null if the field is not set
	 */
	public PayeeNameAndAddress getPayeeNameAndAddress() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._023_PAYEE_NAME_ADDRESS))
			return null;
		return new PayeeNameAndAddress(getPrivate(PrivateBits._023_PAYEE_NAME_ADDRESS));
	}

	public void setPayeeNameAndAddress(PayeeNameAndAddress payeeNameAndAddress) throws Exception
	{
		clearPrivateField(PrivateBits._023_PAYEE_NAME_ADDRESS);
		setPrivate(PrivateBits._023_PAYEE_NAME_ADDRESS, payeeNameAndAddress.toMsg());
	}

	/**
	 * @return the subfields of field 127.25, or null if the field is not set
	 */
	public IccData getIccData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._025_ICC_DATA))
			return null;
		return new IccData(getPrivate(PrivateBits._025_ICC_DATA));
	}

	public void setIccData(IccData iccData) throws Exception
	{
		clearPrivateField(PrivateBits._025_ICC_DATA);
		setPrivate(PrivateBits._025_ICC_DATA, iccData.toMsg());
	}

	/**
	 * @return the subfields of field 127.29, or null if the field is not set
	 */
	public Secure3DData getSecure3DData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._029_3D_SECURE_DATA))
			return null;
		return new Secure3DData(getPrivate(PrivateBits._029_3D_SECURE_DATA));
	}

	public void setSecure3DData(Secure3DData secure3DData) throws Exception
	{
		clearPrivateField(PrivateBits._029_3D_SECURE_DATA);
		setPrivate(PrivateBits._029_3D_SECURE_DATA, secure3DData.toMsg());
	}

	/**
	 * @return the subfields of field 127.32, or null if the field is not set
	 */
	public UcafData getUcafData() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._032_UCAF_DATA))
			return null;
		return new UcafData(getPrivate(PrivateBits._032_UCAF_DATA));
	}

	public void setUcafData(UcafData ucafData) throws Exception
	{
		clearPrivateField(PrivateBits._032_UCAF_DATA);
		setPrivate(PrivateBits._032_UCAF_DATA, ucafData.toMsg());
	}

	/**
	 * @return the subfields of field 127.34, or null if the field is not set
	 */
	public AccountTypeQualifiers getAccountTypeQualifiers() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._034_ACC_TYPE_QUALIFIERS))
			return null;
		return new AccountTypeQualifiers(getPrivate(PrivateBits._034_ACC_TYPE_QUALIFIERS));
	}

	public void setAccountTypeQualifiers(AccountTypeQualifiers accountTypeQualifiers) throws Exception
	{
		clearPrivateField(PrivateBits._034_ACC_TYPE_QUALIFIERS);
		setPrivate(PrivateBits._034_ACC_TYPE_QUALIFIERS, accountTypeQualifiers.toMsg());
	}

	/**
	 * @return the subfields of field 127.38, or null if the field is not set
	 */
	public AdditionalPosDataCode getAdditionalPosDataCode() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._038_ADDITIONAL_POS_DATA_CODE))
			return null;
		return new AdditionalPosDataCode(getPrivate(PrivateBits._038_ADDITIONAL_POS_DATA_CODE));
	}

	public void setAdditionalPosDataCode(AdditionalPosDataCode additionalPosDataCode) throws Exception
	{
		clearPrivateField(PrivateBits._038_ADDITIONAL_POS_DATA_CODE);
		setPrivate(PrivateBits._038_ADDITIONAL_POS_DATA_CODE, additionalPosDataCode.toMsg());
	}

	/**
	 * @return the subfields of field 127.40, or null if the field is not set
	 */
	public TransactionReference getTransactionReference() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._040_TRANSACTION_REFERENCE))
			return null;
		return new TransactionReference(getPrivate(PrivateBits._040_TRANSACTION_REFERENCE));
	}

	public void setTransactionReference(TransactionReference transactionReference) throws Exception
	{
		clearPrivateField(PrivateBits._040_TRANSACTION_REFERENCE);
		setPrivate(PrivateBits._040_TRANSACTION_REFERENCE, transactionReference.toMsg());
	}

	/**
	 * @return the subfields of field 127.48, or null if the field is not set
	 */
	public DccStatusCode getDccStatusCode() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE))
			return null;
		return new DccStatusCode(getPrivate(PrivateBits._048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE));
	}

	public void setDccStatusCode(DccStatusCode dccStatusCode) throws Exception
	{
		clearPrivateField(PrivateBits._048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE);
		setPrivate(PrivateBits._048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE, dccStatusCode.toMsg());
	}

	/**
	 * @return the subfields of field 127.60, or null if the field is not set
	 */
	public DistributedContext getDistributedContext() throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._060_DISTRIBUTED_CONTEXT))
			return null;
		return new DistributedContext(getPrivate(PrivateBits._060_DISTRIBUTED_CONTEXT));
	}

	public void setDistributedContext(DistributedContext distributedContext) throws Exception
	{
		clearPrivateField(PrivateBits._060_DISTRIBUTED_CONTEXT);
		setPrivate(PrivateBits._060_DISTRIBUTED_CONTEXT, distributedContext.toMsg());
	}

	/**
	 * @return the subfields of field 22, or null if the field is not set
	 */
	public PosEntryMode getPosEntryMode() throws Exception
	{
		if (!isFieldSet(Bit._022_POS_ENTRY_MODE))
			return null;
		return new PosEntryMode(get(Bit._022_POS_ENTRY_MODE));
	}

	public void setPosEntryMode(PosEntryMode posEntryMode) throws Exception
	{
		clearField(Bit._022_POS_ENTRY_MODE);
		set(Bit._022_POS_ENTRY_MODE, posEntryMode.toMsg());
	}

	/**
	 * @return the subfields of field 40, or null if the field is not set
	 */
	public ServiceRestrictionCode getServiceRestrictionCode() throws Exception
	{
		if (!isFieldSet(Bit._040_SERVICE_RESTRICTION_CODE))
			return null;
		return new ServiceRestrictionCode(get(Bit._040_SERVICE_RESTRICTION_CODE));
	}

	public void setServiceRestrictionCode(ServiceRestrictionCode serviceRestrictionCode) throws Exception
	{
		clearField(Bit._040_SERVICE_RESTRICTION_CODE);
		set(Bit._040_SERVICE_RESTRICTION_CODE, serviceRestrictionCode.toMsg());
	}

	/**
	 * @return the subfields of field 57, or null if the field is not set
	 */
	public AuthorizationLifeCycleCode getAuthorizationLifeCycleCode() throws Exception
	{
		if (!isFieldSet(Bit._057_AUTHORISATION_LIFE_CYCLE))
			return null;
		return new AuthorizationLifeCycleCode(get(Bit._057_AUTHORISATION_LIFE_CYCLE));
	}

	public void setAuthorizationLifeCycleCode(AuthorizationLifeCycleCode authorizationLifeCycleCode) throws Exception
	{
		clearField(Bit._057_AUTHORISATION_LIFE_CYCLE);
		set(Bit._057_AUTHORISATION_LIFE_CYCLE, authorizationLifeCycleCode.toMsg());
	}

	/**
	 * @return the subfields of field 95, or null if the field is not set
	 */
	public ReplacementAmounts getReplacementAmounts() throws Exception
	{
		if (!isFieldSet(Bit._095_REPLACEMENT_AMOUNTS))
			return null;
		return new ReplacementAmounts(get(Bit._095_REPLACEMENT_AMOUNTS));
	}

	public void setReplacementAmounts(ReplacementAmounts replacementAmounts) throws Exception
	{
		clearField(Bit._095_REPLACEMENT_AMOUNTS);
		set(Bit._095_REPLACEMENT_AMOUNTS, replacementAmounts.toMsg());
	}

	/**
	 * @return the subfields of field 123, or null if the field is not set
	 */
	public PosDataCode getPosDataCode() throws Exception
	{
		if (!isFieldSet(Bit._123_POS_DATA_CODE))
			return null;
		return new PosDataCode(get(Bit._123_POS_DATA_CODE));
	}

	public void setPosDataCode(PosDataCode posDataCode) throws Exception
	{
		clearField(Bit._123_POS_DATA_CODE);
		set(Bit._123_POS_DATA_CODE, posDataCode.toMsg());
	}

	/**
	 * @return the subfields of field 127.49, or null if the field is not set
	 */
	public CardAcceptorAdditionalData getCardAcceptorAdditionalData()
			throws Exception
	{
		if (!isPrivateFieldSet(PrivateBits._049_CARD_ACCEPTOR_ADDITIONAL_DATA))
			return null;
		return new CardAcceptorAdditionalData(
				getPrivate(PrivateBits._049_CARD_ACCEPTOR_ADDITIONAL_DATA));
	}

	public void setCardAcceptorAdditionalData(
			CardAcceptorAdditionalData cardAcceptorAdditionalData)
			throws Exception
	{
		clearPrivateField(PrivateBits._049_CARD_ACCEPTOR_ADDITIONAL_DATA);
		setPrivate(PrivateBits._049_CARD_ACCEPTOR_ADDITIONAL_DATA,
				cardAcceptorAdditionalData.pack());
	}

	/**
	 * @return the accounts held in field 48 of the response to a linked
	 *         account inquiry, or null if the field is not set
	 */
	public LinkedAccounts getLinkedAccounts() throws Exception
	{
		if (!isFieldSet(Bit._048_ADDITIONAL_DATA))
			return null;
		return new LinkedAccounts(get(Bit._048_ADDITIONAL_DATA));
	}

	public void setLinkedAccounts(LinkedAccounts linkedAccounts)
			throws Exception
	{
		clearField(Bit._048_ADDITIONAL_DATA);
		set(Bit._048_ADDITIONAL_DATA, linkedAccounts.toMsg());
	}

	/**
	 * @return the mini-statement held in field 48, or null if the field is
	 *         not set
	 */
	public MiniStatement getMiniStatement() throws Exception
	{
		if (!isFieldSet(Bit._048_ADDITIONAL_DATA))
			return null;
		return MiniStatement.parse(get(Bit._048_ADDITIONAL_DATA));
	}

	public void setMiniStatement(MiniStatement miniStatement) throws Exception
	{
		clearField(Bit._048_ADDITIONAL_DATA);
		set(Bit._048_ADDITIONAL_DATA, miniStatement.toMsg());
	}

	@Override
	protected String toString(int field, String prefix) throws Exception
	{
		if (field == Bit._127_POSTILION_PRIVATE_BITS)
		{
			String privateFields = _postilionPrivateFields.display(prefix + "   ");
			if (privateFields.length() == 0)
				return prefix + "   127 [no private fields set]";
			return privateFields;
		}

		return fixLengthType(field, super.toString(field, prefix));
	}

	/**
	 * The core library derives the length type shown for a variable length
	 * field (e.g. L2Var) from the maximum length of the field, which is wrong
	 * for fields such as 123 (an15, LLLVAR). This replaces it with the number
	 * of length digits that are actually packed.
	 */
	private String fixLengthType(int field, String line)
	{
		IFieldDescriptor descriptor = template.get(field);
		if (descriptor == null)
			return line;
		int lengthOfLength = descriptor.getLengthFormatter()
				.getLengthOfLengthIndicator();
		int start = line.indexOf('[') + 1;
		if (lengthOfLength <= 0 || lengthOfLength > 9 || start == 0
				|| !line.startsWith("Var", start + 2)
				|| line.charAt(start) != 'L')
			return line;
		return line.substring(0, start + 1) + lengthOfLength
				+ line.substring(start + 2);
	}

}
