package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.15 - Address Verification Data (ans..29, LLVAR).
 * <p>
 * Cardholder address information for a mail order or airline transaction.
 * Both subfields are left justified, space-filled.
 */
public class AddressVerificationData
{
	private String	postalCode;
	private String	address;

	public AddressVerificationData()
	{
	}

	public AddressVerificationData(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.postalCode = FixedLayout.text(data, 0, 9);
		this.address = data != null && data.length() > 9 ? FixedLayout.text(
				data, 9, 20) : null;
	}

	/**
	 * The address is omitted when it is not set, which gives a field of
	 * length 9.
	 */
	public String toMsg()
	{
		String msg = FixedLayout.left("postalCode", postalCode, 9);
		if (address == null || address.length() == 0)
			return msg;
		return msg + FixedLayout.left("address", address, 20);
	}

	/** The alphanumeric postal/ZIP code (positions 1 - 9). */
	public String getPostalCode()
	{
		return postalCode;
	}

	public void setPostalCode(String postalCode)
	{
		this.postalCode = postalCode;
	}

	/**
	 * The alphanumeric cardholder address (positions 10 - 29), null if it
	 * was omitted.
	 */
	public String getAddress()
	{
		return address;
	}

	public void setAddress(String address)
	{
		this.address = address;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
