package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.29 - 3-D Secure Data (b40).
 * <p>
 * Made up of two binary subfields of 20 bytes each. As with every binary
 * field in this library the values are hex strings, two characters a byte.
 */
public class Secure3DData
{
	/** The length of the field as a hex string. */
	public static final int	LENGTH	= 80;

	private String			transactionIdentifier;
	private String			cavv;

	public Secure3DData()
	{
	}

	public Secure3DData(String hexData)
	{
		fromMsg(hexData);
	}

	public void fromMsg(String hexData)
	{
		this.transactionIdentifier = FixedLayout.part(hexData, 0, 40);
		this.cavv = FixedLayout.part(hexData, 40, 40);
	}

	/** Values shorter than 20 bytes are right padded with binary zeroes. */
	public String toMsg()
	{
		return pad("transactionIdentifier", transactionIdentifier)
				+ pad("cavv", cavv);
	}

	private static String pad(String name, String hex)
	{
		String value = hex == null ? "" : hex;
		if (value.length() > 40)
			throw new IllegalArgumentException(name
					+ " is longer than 20 bytes: [" + value + "]");
		StringBuilder sb = new StringBuilder(value);
		while (sb.length() < 40)
			sb.append('0');
		return sb.toString();
	}

	/** The Transaction Identifier (XID) (positions 1 to 20), 40 hex characters. */
	public String getTransactionIdentifier()
	{
		return transactionIdentifier;
	}

	public void setTransactionIdentifier(String transactionIdentifier)
	{
		this.transactionIdentifier = transactionIdentifier;
	}

	/** The Cardholder Authentication Verification Value (CAVV) (positions 21 to 40), 40 hex characters. */
	public String getCavv()
	{
		return cavv;
	}

	public void setCavv(String cavv)
	{
		this.cavv = cavv;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
