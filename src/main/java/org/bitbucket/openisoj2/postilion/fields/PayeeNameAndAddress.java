package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.23 - Payee name and address.
 * <p>
 * Identification and billing information for a payee. All subfields are left-justified, space filled to the right.
 */
public class PayeeNameAndAddress
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 253;

	private String	name;
	private String	addressLine1;
	private String	addressLine2;
	private String	addressLine3;
	private String	city;
	private String	region;
	private String	postalCode;
	private String	countryCode;
	private String	phone;

	public PayeeNameAndAddress()
	{
	}

	public PayeeNameAndAddress(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.name = FixedLayout.text(data, 0, 35);
		this.addressLine1 = FixedLayout.text(data, 35, 35);
		this.addressLine2 = FixedLayout.text(data, 70, 35);
		this.addressLine3 = FixedLayout.text(data, 105, 35);
		this.city = FixedLayout.text(data, 140, 35);
		this.region = FixedLayout.text(data, 175, 20);
		this.postalCode = FixedLayout.text(data, 195, 20);
		this.countryCode = FixedLayout.text(data, 215, 3);
		this.phone = FixedLayout.text(data, 218, 35);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("name", name, 35));
		sb.append(FixedLayout.left("addressLine1", addressLine1, 35));
		sb.append(FixedLayout.left("addressLine2", addressLine2, 35));
		sb.append(FixedLayout.left("addressLine3", addressLine3, 35));
		sb.append(FixedLayout.left("city", city, 35));
		sb.append(FixedLayout.left("region", region, 20));
		sb.append(FixedLayout.left("postalCode", postalCode, 20));
		sb.append(FixedLayout.left("countryCode", countryCode, 3));
		sb.append(FixedLayout.left("phone", phone, 35));
		return sb.toString();
	}

	/** Name of the payee. */
	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	/** First address line. */
	public String getAddressLine1()
	{
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1)
	{
		this.addressLine1 = addressLine1;
	}

	/** Second address line. */
	public String getAddressLine2()
	{
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2)
	{
		this.addressLine2 = addressLine2;
	}

	/** Third address line. */
	public String getAddressLine3()
	{
		return addressLine3;
	}

	public void setAddressLine3(String addressLine3)
	{
		this.addressLine3 = addressLine3;
	}

	/** City payee is located in. */
	public String getCity()
	{
		return city;
	}

	public void setCity(String city)
	{
		this.city = city;
	}

	/** Region / State the City is located in. */
	public String getRegion()
	{
		return region;
	}

	public void setRegion(String region)
	{
		this.region = region;
	}

	/** Postal code of the City. */
	public String getPostalCode()
	{
		return postalCode;
	}

	public void setPostalCode(String postalCode)
	{
		this.postalCode = postalCode;
	}

	/** A 3 letter ISO country code. */
	public String getCountryCode()
	{
		return countryCode;
	}

	public void setCountryCode(String countryCode)
	{
		this.countryCode = countryCode;
	}

	/** Phone number of payee. */
	public String getPhone()
	{
		return phone;
	}

	public void setPhone(String phone)
	{
		this.phone = phone;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
