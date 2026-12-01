package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.13 - POS Geographic Data.
 * <p>
 * Where the POS device is physically located, as defined in ANSI X9.2 (1988). Subfields that are not used are set to spaces.
 */
public class PosGeographicData
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 17;

	private String	stateCode;
	private String	countyCode;
	private String	postalServiceCode;
	private String	countryCode;

	public PosGeographicData()
	{
	}

	public PosGeographicData(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.stateCode = FixedLayout.text(data, 0, 2);
		this.countyCode = FixedLayout.text(data, 2, 3);
		this.postalServiceCode = FixedLayout.text(data, 5, 9);
		this.countryCode = FixedLayout.text(data, 14, 3);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("stateCode", stateCode, 2));
		sb.append(FixedLayout.left("countyCode", countyCode, 3));
		sb.append(FixedLayout.left("postalServiceCode", postalServiceCode, 9));
		sb.append(FixedLayout.left("countryCode", countryCode, 3));
		return sb.toString();
	}

	/** The numeric state code (positions 1 - 2). */
	public String getStateCode()
	{
		return stateCode;
	}

	public void setStateCode(String stateCode)
	{
		this.stateCode = stateCode;
	}

	/** The numeric county code (positions 3 - 5). */
	public String getCountyCode()
	{
		return countyCode;
	}

	public void setCountyCode(String countyCode)
	{
		this.countyCode = countyCode;
	}

	/** The alphanumeric postal service code (positions 6 - 14). */
	public String getPostalServiceCode()
	{
		return postalServiceCode;
	}

	public void setPostalServiceCode(String postalServiceCode)
	{
		this.postalServiceCode = postalServiceCode;
	}

	/** The numeric country code (positions 15 - 17). */
	public String getCountryCode()
	{
		return countryCode;
	}

	public void setCountryCode(String countryCode)
	{
		this.countryCode = countryCode;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
