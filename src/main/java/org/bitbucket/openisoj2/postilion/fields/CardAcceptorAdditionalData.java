package org.bitbucket.openisoj2.postilion.fields;

import java.util.TreeSet;

import org.bitbucket.openisoj2.core.AMessage;
import org.bitbucket.openisoj2.core.Field;
import org.bitbucket.openisoj2.core.FieldDescriptor;
import org.bitbucket.openisoj2.core.IField;
import org.bitbucket.openisoj2.core.IFieldDescriptor;
import org.bitbucket.openisoj2.core.Template;
import org.bitbucket.openisoj2.core.exceptions.UnknownFieldException;
import org.bitbucket.openisoj2.core.fieldvalidator.FieldValidators;
import org.bitbucket.openisoj2.core.lengthformatters.FixedLengthFormatter;
import org.bitbucket.openisoj2.core.lengthformatters.VariableLengthFormatter;
import org.bitbucket.openisoj2.postilion.AsciiFormatter;

/**
 * Field 127.49 - Card Acceptor Additional Data (b..999, LLLVAR).
 * <p>
 * Additional data relating to the card acceptor. The field uses a bitmap
 * message structure: an 8 byte bitmap followed by the subfields that are
 * present, each with its own fixed or variable length format.
 */
public class CardAcceptorAdditionalData extends AMessage
{
	/**
	 * The character set that field 127 and field 127.49 are carried in. It
	 * maps every byte to a character, which keeps the binary bitmap intact.
	 */
	public static final String	ENCODING	= "windows-1256";

	/** The subfields of field 127.49. */
	public static final class Bit
	{
		/** ans..16, LLVAR - A phone number for the Card Acceptor. */
		public static final int	_002_CARD_ACCEPTOR_PHONE_NUMBER						= 2;
		/** ans..99, LLVAR - A street address associated with the card acceptor. */
		public static final int	_003_STREET_ADDRESS									= 3;
		/** ans..16, LLVAR - A phone number for the retailer associated with the card acceptor. */
		public static final int	_004_RETAILER_PHONE_NUMBER							= 4;
		/** ans3 - A state or province code for the retailer associated with the card acceptor. */
		public static final int	_005_COUNTRY_SUBDIVISION_CODE						= 5;
		/** ans..255, LLLVAR - A website address for the retailer associated with the card acceptor. */
		public static final int	_006_URL											= 6;
		/** ans..16, LLVAR - A customer service phone number for the retailer. */
		public static final int	_007_CUSTOMER_SERVICE_PHONE_NUMBER					= 7;
		/** ans..25, LLLVAR - Secondary phone numbers, customer service operation hours, contact name. */
		public static final int	_008_ADDITIONAL_CONTACT_INFORMATION					= 8;
		/** ans..21, LLLVAR - A tax ID for the retailer associated with the card acceptor. */
		public static final int	_009_TAX_ID											= 9;
		/** ans..6, LLLVAR - A partner ID established between the card acceptor and the issuer. */
		public static final int	_010_PARTNER_ID_CODE								= 10;
		/** ans..13, LLLVAR - The city of the location of the physical interaction with the customer. */
		public static final int	_011_SERVICE_LOCATION_CITY_NAME						= 11;
		/** ans3 - The state or province of the location of the physical interaction with the customer. */
		public static final int	_012_SERVICE_LOCATION_COUNTRY_SUBDIVISION_CODE		= 12;
		/** ans3 - The country code of the location of the physical interaction with the customer. */
		public static final int	_013_SERVICE_LOCATION_COUNTRY_CODE					= 13;
		/** ans..10, LLLVAR - The postal code of the location of the physical interaction with the customer. */
		public static final int	_014_SERVICE_LOCATION_POSTAL_CODE					= 14;
		/** ns..20, LLLVAR - The geographic coordinates of the card acceptor. */
		public static final int	_015_CARD_ACCEPTOR_GEOGRAPHIC_COORDINATES			= 15;
		/** ns..20, LLLVAR - The geographic coordinates of the location of the physical interaction with the customer. */
		public static final int	_016_SERVICE_LOCATION_GEOGRAPHIC_COORDINATES		= 16;

		private Bit()
		{
		}
	}

	private static final String[]	NAMES	= new String[17];

	private static Template			_template;

	static
	{
		NAMES[2] = "Card Acceptor Phone Number";
		NAMES[3] = "Street Address";
		NAMES[4] = "Retailer Phone Number";
		NAMES[5] = "Country Subdivision Code";
		NAMES[6] = "URL";
		NAMES[7] = "Customer Service Phone Number";
		NAMES[8] = "Additional Contact Information";
		NAMES[9] = "Tax ID";
		NAMES[10] = "Partner ID Code";
		NAMES[11] = "Service Location City Name";
		NAMES[12] = "Service Location Country Subdivision Code";
		NAMES[13] = "Service Location Country Code";
		NAMES[14] = "Service Location Postal Code";
		NAMES[15] = "Card Acceptor Geographic Coordinates";
		NAMES[16] = "Service Location Geographic Coordinates";

		try
		{
			_template = new Template();
			_template.put(Bit._002_CARD_ACCEPTOR_PHONE_NUMBER, var(2, 16));
			_template.put(Bit._003_STREET_ADDRESS, var(2, 99));
			_template.put(Bit._004_RETAILER_PHONE_NUMBER, var(2, 16));
			_template.put(Bit._005_COUNTRY_SUBDIVISION_CODE, fixed(3));
			_template.put(Bit._006_URL, var(3, 255));
			_template.put(Bit._007_CUSTOMER_SERVICE_PHONE_NUMBER, var(2, 16));
			_template.put(Bit._008_ADDITIONAL_CONTACT_INFORMATION, var(3, 25));
			_template.put(Bit._009_TAX_ID, var(3, 21));
			_template.put(Bit._010_PARTNER_ID_CODE, var(3, 6));
			_template.put(Bit._011_SERVICE_LOCATION_CITY_NAME, var(3, 13));
			_template.put(Bit._012_SERVICE_LOCATION_COUNTRY_SUBDIVISION_CODE,
					fixed(3));
			_template.put(Bit._013_SERVICE_LOCATION_COUNTRY_CODE, fixed(3));
			_template.put(Bit._014_SERVICE_LOCATION_POSTAL_CODE, var(3, 10));
			_template.put(Bit._015_CARD_ACCEPTOR_GEOGRAPHIC_COORDINATES,
					var(3, 20));
			_template.put(Bit._016_SERVICE_LOCATION_GEOGRAPHIC_COORDINATES,
					var(3, 20));
		}
		catch (Exception ex)
		{
			throw new ExceptionInInitializerError(ex);
		}
	}

	// The subfields are free text (names, addresses) that may be in the
	// national character set, so they are carried in the field's encoding
	// and not restricted to ASCII.
	private static IFieldDescriptor var(int lengthOfLength, int maxLength)
			throws Exception
	{
		return new FieldDescriptor(new VariableLengthFormatter(lengthOfLength,
				maxLength), FieldValidators.getNone(), new AsciiFormatter(
				ENCODING), null, null);
	}

	private static IFieldDescriptor fixed(int length)
	{
		return new FieldDescriptor(new FixedLengthFormatter(length),
				FieldValidators.getNone(), new AsciiFormatter(ENCODING), null,
				null);
	}

	public CardAcceptorAdditionalData()
	{
		super(_template);
	}

	/**
	 * @param fieldValue
	 *            the value of field 127.49
	 */
	public CardAcceptorAdditionalData(String fieldValue) throws Exception
	{
		this();
		unpack(fieldValue);
	}

	@Override
	protected IField createField(int field) throws UnknownFieldException
	{
		if (template.containsKey(field))
			return new Field(field, template.get(field));

		throw new UnknownFieldException(Integer.toString(field));
	}

	/**
	 * Reads the subfields from the value of field 127.49.
	 */
	public void unpack(String fieldValue) throws Exception
	{
		unpack(fieldValue.getBytes(ENCODING), 0);
	}

	/**
	 * @return the value to set in field 127.49
	 */
	public String pack() throws Exception
	{
		return new String(toMsg(), ENCODING);
	}

	/** @return the name the specification gives a subfield */
	public static String getName(int subfield)
	{
		return subfield > 0 && subfield < NAMES.length ? NAMES[subfield] : null;
	}

	/**
	 * @return one line per subfield that is set, each starting with the
	 *         prefix
	 */
	public String describe(String prefix)
	{
		StringBuilder sb = new StringBuilder();
		for (Integer field : new TreeSet<Integer>(template.keySet()))
		{
			if (!isFieldSet(field))
				continue;
			if (sb.length() > 0)
				sb.append(System.getProperty("line.separator"));
			sb.append(prefix).append("[");
			if (field < 100)
				sb.append('0');
			if (field < 10)
				sb.append('0');
			sb.append(field).append(" ").append(NAMES[field]).append("] = [")
					.append(get(field)).append("]");
		}
		return sb.toString();
	}

	private void setFixed(int field, String value)
			throws UnknownFieldException
	{
		set(field, FixedLayout.left(NAMES[field], value, 3));
	}

	public String getCardAcceptorPhoneNumber()
	{
		return get(Bit._002_CARD_ACCEPTOR_PHONE_NUMBER);
	}

	public void setCardAcceptorPhoneNumber(String value)
			throws UnknownFieldException
	{
		set(Bit._002_CARD_ACCEPTOR_PHONE_NUMBER, value);
	}

	public String getStreetAddress()
	{
		return get(Bit._003_STREET_ADDRESS);
	}

	public void setStreetAddress(String value) throws UnknownFieldException
	{
		set(Bit._003_STREET_ADDRESS, value);
	}

	public String getRetailerPhoneNumber()
	{
		return get(Bit._004_RETAILER_PHONE_NUMBER);
	}

	public void setRetailerPhoneNumber(String value)
			throws UnknownFieldException
	{
		set(Bit._004_RETAILER_PHONE_NUMBER, value);
	}

	public String getCountrySubdivisionCode()
	{
		return get(Bit._005_COUNTRY_SUBDIVISION_CODE);
	}

	/** Values shorter than 3 characters are space-filled. */
	public void setCountrySubdivisionCode(String value)
			throws UnknownFieldException
	{
		setFixed(Bit._005_COUNTRY_SUBDIVISION_CODE, value);
	}

	public String getUrl()
	{
		return get(Bit._006_URL);
	}

	public void setUrl(String value) throws UnknownFieldException
	{
		set(Bit._006_URL, value);
	}

	public String getCustomerServicePhoneNumber()
	{
		return get(Bit._007_CUSTOMER_SERVICE_PHONE_NUMBER);
	}

	public void setCustomerServicePhoneNumber(String value)
			throws UnknownFieldException
	{
		set(Bit._007_CUSTOMER_SERVICE_PHONE_NUMBER, value);
	}

	public String getAdditionalContactInformation()
	{
		return get(Bit._008_ADDITIONAL_CONTACT_INFORMATION);
	}

	public void setAdditionalContactInformation(String value)
			throws UnknownFieldException
	{
		set(Bit._008_ADDITIONAL_CONTACT_INFORMATION, value);
	}

	public String getTaxId()
	{
		return get(Bit._009_TAX_ID);
	}

	public void setTaxId(String value) throws UnknownFieldException
	{
		set(Bit._009_TAX_ID, value);
	}

	public String getPartnerIdCode()
	{
		return get(Bit._010_PARTNER_ID_CODE);
	}

	public void setPartnerIdCode(String value) throws UnknownFieldException
	{
		set(Bit._010_PARTNER_ID_CODE, value);
	}

	public String getServiceLocationCityName()
	{
		return get(Bit._011_SERVICE_LOCATION_CITY_NAME);
	}

	public void setServiceLocationCityName(String value)
			throws UnknownFieldException
	{
		set(Bit._011_SERVICE_LOCATION_CITY_NAME, value);
	}

	public String getServiceLocationCountrySubdivisionCode()
	{
		return get(Bit._012_SERVICE_LOCATION_COUNTRY_SUBDIVISION_CODE);
	}

	/** Values shorter than 3 characters are space-filled. */
	public void setServiceLocationCountrySubdivisionCode(String value)
			throws UnknownFieldException
	{
		setFixed(Bit._012_SERVICE_LOCATION_COUNTRY_SUBDIVISION_CODE, value);
	}

	public String getServiceLocationCountryCode()
	{
		return get(Bit._013_SERVICE_LOCATION_COUNTRY_CODE);
	}

	/** Values shorter than 3 characters are space-filled. */
	public void setServiceLocationCountryCode(String value)
			throws UnknownFieldException
	{
		setFixed(Bit._013_SERVICE_LOCATION_COUNTRY_CODE, value);
	}

	public String getServiceLocationPostalCode()
	{
		return get(Bit._014_SERVICE_LOCATION_POSTAL_CODE);
	}

	public void setServiceLocationPostalCode(String value)
			throws UnknownFieldException
	{
		set(Bit._014_SERVICE_LOCATION_POSTAL_CODE, value);
	}

	public String getCardAcceptorGeographicCoordinates()
	{
		return get(Bit._015_CARD_ACCEPTOR_GEOGRAPHIC_COORDINATES);
	}

	public void setCardAcceptorGeographicCoordinates(String value)
			throws UnknownFieldException
	{
		set(Bit._015_CARD_ACCEPTOR_GEOGRAPHIC_COORDINATES, value);
	}

	public String getServiceLocationGeographicCoordinates()
	{
		return get(Bit._016_SERVICE_LOCATION_GEOGRAPHIC_COORDINATES);
	}

	public void setServiceLocationGeographicCoordinates(String value)
			throws UnknownFieldException
	{
		set(Bit._016_SERVICE_LOCATION_GEOGRAPHIC_COORDINATES, value);
	}
}
