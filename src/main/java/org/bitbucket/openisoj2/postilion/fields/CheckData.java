package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.7 - Check Data (ans..70, LLVAR).
 * <p>
 * Check guarantee or check verification data. The first 2 digits indicate
 * which of the four formats the field is in, and so which of the subfields
 * are used.
 */
public class CheckData
{
	/** Driver license: check number, state code, date of birth, license number. */
	public static final String	FORMAT_00_DRIVER_LICENSE	= "00";
	/** Formatted MICR: check number, state code, institution code, MICR account number, ZIP code, optional check digit. */
	public static final String	FORMAT_01_FORMATTED_MICR	= "01";
	/** Plastic card account number: check number, state code. The account number is carried in field 2 or 35. */
	public static final String	FORMAT_02_PLASTIC_CARD		= "02";
	/** Unformatted MICR: MICR data. */
	public static final String	FORMAT_03_UNFORMATTED_MICR	= "03";

	private String	format;
	private String	checkNumber;
	private String	stateCode;
	private String	dateOfBirth;
	private String	driversLicenseNumber;
	private String	institutionCode;
	private String	micrAccountNumber;
	private String	zipCode;
	private String	institutionCodeCheckDigit;
	private String	micrData;

	public CheckData()
	{
	}

	public CheckData(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		format = FixedLayout.part(data, 0, 2);
		checkNumber = stateCode = dateOfBirth = driversLicenseNumber = null;
		institutionCode = micrAccountNumber = zipCode = null;
		institutionCodeCheckDigit = micrData = null;

		if (FORMAT_03_UNFORMATTED_MICR.equals(format))
		{
			micrData = FixedLayout.text(data, 2, 65);
			return;
		}
		if (!FORMAT_00_DRIVER_LICENSE.equals(format)
				&& !FORMAT_01_FORMATTED_MICR.equals(format)
				&& !FORMAT_02_PLASTIC_CARD.equals(format))
			throw new IllegalArgumentException("Unknown check data format ["
					+ format + "]");

		checkNumber = FixedLayout.text(data, 2, 6);
		stateCode = FixedLayout.text(data, 8, 2);
		if (FORMAT_00_DRIVER_LICENSE.equals(format))
		{
			dateOfBirth = FixedLayout.text(data, 10, 6);
			driversLicenseNumber = FixedLayout.text(data, 16, 24);
		}
		else if (FORMAT_01_FORMATTED_MICR.equals(format))
		{
			institutionCode = FixedLayout.text(data, 10, 8);
			micrAccountNumber = FixedLayout.text(data, 18, 16);
			zipCode = FixedLayout.text(data, 34, 9);
			if (data.length() > 43)
				institutionCodeCheckDigit = FixedLayout.part(data, 43, 1);
		}
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		if (FORMAT_03_UNFORMATTED_MICR.equals(format))
			return sb.append(format)
					.append(FixedLayout.left("micrData", micrData, 65))
					.toString();
		if (!FORMAT_00_DRIVER_LICENSE.equals(format)
				&& !FORMAT_01_FORMATTED_MICR.equals(format)
				&& !FORMAT_02_PLASTIC_CARD.equals(format))
			throw new IllegalArgumentException("Unknown check data format ["
					+ format + "]");

		sb.append(format);
		sb.append(FixedLayout.left("checkNumber", checkNumber, 6));
		sb.append(FixedLayout.left("stateCode", stateCode, 2));
		if (FORMAT_00_DRIVER_LICENSE.equals(format))
		{
			sb.append(FixedLayout.left("dateOfBirth", dateOfBirth, 6));
			sb.append(FixedLayout.left("driversLicenseNumber",
					driversLicenseNumber, 24));
		}
		else if (FORMAT_01_FORMATTED_MICR.equals(format))
		{
			sb.append(FixedLayout.left("institutionCode", institutionCode, 8));
			sb.append(FixedLayout.left("micrAccountNumber", micrAccountNumber,
					16));
			sb.append(FixedLayout.left("zipCode", zipCode, 9));
			if (institutionCodeCheckDigit != null
					&& institutionCodeCheckDigit.length() > 0)
				sb.append(FixedLayout.left("institutionCodeCheckDigit",
						institutionCodeCheckDigit, 1));
		}
		return sb.toString();
	}

	/** The format of the field, one of the FORMAT constants. */
	public String getFormat()
	{
		return format;
	}

	public void setFormat(String format)
	{
		this.format = format;
	}

	/** Check number, 6 characters (formats 00, 01 and 02). */
	public String getCheckNumber()
	{
		return checkNumber;
	}

	public void setCheckNumber(String checkNumber)
	{
		this.checkNumber = checkNumber;
	}

	/** State code, 2 characters, space-filled if not available (formats 00, 01 and 02). */
	public String getStateCode()
	{
		return stateCode;
	}

	public void setStateCode(String stateCode)
	{
		this.stateCode = stateCode;
	}

	/** Date of birth, MMDDYY (format 00). */
	public String getDateOfBirth()
	{
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth)
	{
		this.dateOfBirth = dateOfBirth;
	}

	/** Drivers license number, up to 24 characters (format 00). */
	public String getDriversLicenseNumber()
	{
		return driversLicenseNumber;
	}

	public void setDriversLicenseNumber(String driversLicenseNumber)
	{
		this.driversLicenseNumber = driversLicenseNumber;
	}

	/** Institution code, 8 characters (format 01). */
	public String getInstitutionCode()
	{
		return institutionCode;
	}

	public void setInstitutionCode(String institutionCode)
	{
		this.institutionCode = institutionCode;
	}

	/** MICR account number, up to 16 characters (format 01). */
	public String getMicrAccountNumber()
	{
		return micrAccountNumber;
	}

	public void setMicrAccountNumber(String micrAccountNumber)
	{
		this.micrAccountNumber = micrAccountNumber;
	}

	/** ZIP code, up to 9 characters (format 01). */
	public String getZipCode()
	{
		return zipCode;
	}

	public void setZipCode(String zipCode)
	{
		this.zipCode = zipCode;
	}

	/** Institution code check digit, optional (format 01). */
	public String getInstitutionCodeCheckDigit()
	{
		return institutionCodeCheckDigit;
	}

	public void setInstitutionCodeCheckDigit(String institutionCodeCheckDigit)
	{
		this.institutionCodeCheckDigit = institutionCodeCheckDigit;
	}

	/** MICR data, up to 65 characters (format 03). */
	public String getMicrData()
	{
		return micrData;
	}

	public void setMicrData(String micrData)
	{
		this.micrData = micrData;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
