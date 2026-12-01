package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.32 - UCAF Data (b..33, LLVAR).
 * <p>
 * The MasterCard UCAF (Universal Cardholder Authentication Field) fields for
 * electronic commerce: a one character collection indicator followed by up to
 * 32 characters of Base64 encoded authentication data.
 * <p>
 * The field is binary, so its value in the message is a hex string. This
 * class converts between that hex string and the two readable subfields.
 */
public class UcafData
{
	public static final int	MAX_AUTHENTICATION_DATA_LENGTH	= 32;

	private String			collectionIndicator;
	private String			authenticationData;

	public UcafData()
	{
	}

	/**
	 * @param hexData
	 *            the value of field 127.32
	 */
	public UcafData(String hexData)
	{
		fromMsg(hexData);
	}

	public UcafData(String collectionIndicator, String authenticationData)
	{
		this.collectionIndicator = collectionIndicator;
		this.authenticationData = authenticationData;
	}

	public void fromMsg(String hexData)
	{
		if (hexData == null || hexData.length() < 2
				|| hexData.length() % 2 != 0)
			throw new IllegalArgumentException(
					"UCAF data must be a hex string of at least one byte: ["
							+ hexData + "]");
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < hexData.length(); i += 2)
			sb.append((char) Integer.parseInt(hexData.substring(i, i + 2), 16));
		this.collectionIndicator = sb.substring(0, 1);
		this.authenticationData = sb.length() > 1 ? sb.substring(1) : null;
	}

	/**
	 * @return the hex string to set in field 127.32
	 */
	public String toMsg()
	{
		if (collectionIndicator == null || collectionIndicator.length() != 1)
			throw new IllegalArgumentException(
					"UCAF collection indicator must be one character: ["
							+ collectionIndicator + "]");
		String data = authenticationData == null ? "" : authenticationData;
		if (data.length() > MAX_AUTHENTICATION_DATA_LENGTH)
			throw new IllegalArgumentException(
					"UCAF authentication data is longer than "
							+ MAX_AUTHENTICATION_DATA_LENGTH + " characters");
		String text = collectionIndicator + data;
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < text.length(); i++)
		{
			char c = text.charAt(i);
			if (c > 0xff)
				throw new IllegalArgumentException(
						"UCAF data may only hold single byte characters");
			if (c < 0x10)
				sb.append('0');
			sb.append(Integer.toHexString(c).toUpperCase());
		}
		return sb.toString();
	}

	/**
	 * UCAF collection indicator (n1), see
	 * org.bitbucket.openisoj2.postilion.values.UcafCollectionIndicator.
	 */
	public String getCollectionIndicator()
	{
		return collectionIndicator;
	}

	public void setCollectionIndicator(String collectionIndicator)
	{
		this.collectionIndicator = collectionIndicator;
	}

	/**
	 * UCAF authentication data, a Base64 encoded representation of the binary
	 * authentication data of up to 32 characters. Not present when the
	 * collection indicator is 0.
	 */
	public String getAuthenticationData()
	{
		return authenticationData;
	}

	public void setAuthenticationData(String authenticationData)
	{
		this.authenticationData = authenticationData;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
