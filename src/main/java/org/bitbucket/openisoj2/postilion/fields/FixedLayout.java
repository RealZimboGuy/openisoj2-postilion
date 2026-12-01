package org.bitbucket.openisoj2.postilion.fields;

/**
 * Helpers shared by the fields that are made up of fixed position subfields.
 */
final class FixedLayout
{
	private FixedLayout()
	{
	}

	/**
	 * Returns the characters of a subfield. Data that ends before the
	 * subfield does is treated as if it were space-filled.
	 */
	static String part(String data, int start, int length)
	{
		if (data == null || start >= data.length())
			return "";
		return data.substring(start, Math.min(data.length(), start + length));
	}

	/** As {@link #part} with trailing spaces removed. */
	static String text(String data, int start, int length)
	{
		String value = part(data, start, length);
		int end = value.length();
		while (end > 0 && value.charAt(end - 1) == ' ')
			end--;
		return value.substring(0, end);
	}

	/** Left justifies a value in a subfield, filling it with spaces. */
	static String left(String name, String value, int length)
	{
		StringBuilder sb = new StringBuilder(check(name, value, length));
		while (sb.length() < length)
			sb.append(' ');
		return sb.toString();
	}

	/** Right justifies a value in a subfield, filling it with zeroes. */
	static String zeroFilled(String name, String value, int length)
	{
		String checked = check(name, value, length);
		StringBuilder sb = new StringBuilder();
		for (int i = checked.length(); i < length; i++)
			sb.append('0');
		return sb.append(checked).toString();
	}

	private static String check(String name, String value, int length)
	{
		if (value == null)
			return "";
		if (value.length() > length)
			throw new IllegalArgumentException(name + " is longer than "
					+ length + " characters: [" + value + "]");
		return value;
	}
}
