package org.bitbucket.openisoj2.postilion.structdata;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;

/**
 * Field 127.22 - Structured data, a list of key/value pairs.
 * <p>
 * Each key and each value is packed as a one digit count of the length
 * digits, the length, and then the data. Lengths count the bytes of the data
 * in the character set of the structured data (UTF-8 unless stated), so a
 * value holding characters that take more than one byte is packed and read
 * back correctly.
 * <p>
 * The same layout is used by field 127.40 (Transaction Reference) and by the
 * nested values of keys such as Postilion:TM and Postilion:MetaData.
 */
public class StructuredData extends LinkedHashMap<String, String>
{

	private static final long	serialVersionUID	= -4487506875951903381L;

	public static final Charset	DEFAULT_CHARSET		= Charset.forName("UTF-8");

	private final Charset		charset;

	public StructuredData()
	{
		this(DEFAULT_CHARSET);
	}

	public StructuredData(Charset charset)
	{
		this.charset = charset;
	}

	/**
	 * Creates structured data from its packed form.
	 */
	public StructuredData(String msg) throws Exception
	{
		this(DEFAULT_CHARSET);
		unpack(msg);
	}

	public Charset getCharset()
	{
		return charset;
	}

	public void unpack(String msg) throws Exception
	{
		clear();
		byte[] data = msg.getBytes(charset);
		int[] offset = new int[] { 0 };
		while (offset[0] < data.length)
		{
			String key = readElement(data, offset);
			String value = readElement(data, offset);
			put(key, value);
		}
	}

	private String readElement(byte[] data, int[] offset) throws Exception
	{
		int lengthOfLength = readNumber(data, offset, 1);
		if (lengthOfLength == 0)
			throw new IllegalArgumentException(
					"Structured data length indicator cannot be zero digits long");
		int length = readNumber(data, offset, lengthOfLength);
		if (offset[0] + length > data.length)
			throw new IllegalArgumentException(
					"Structured data element runs past the end of the data");
		String element = new String(data, offset[0], length, charset);
		offset[0] += length;
		return element;
	}

	private int readNumber(byte[] data, int[] offset, int digits)
	{
		if (offset[0] + digits > data.length)
			throw new IllegalArgumentException(
					"Structured data length runs past the end of the data");
		int number = 0;
		for (int i = 0; i < digits; i++)
		{
			int digit = data[offset[0] + i] - '0';
			if (digit < 0 || digit > 9)
				throw new IllegalArgumentException(
						"Structured data length is not numeric");
			number = number * 10 + digit;
		}
		offset[0] += digits;
		return number;
	}

	public String toMsg() throws Exception
	{
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		for (java.util.Map.Entry<String, String> entry : this.entrySet())
		{
			writeElement(out, entry.getKey());
			writeElement(out, entry.getValue());
		}
		return new String(out.toByteArray(), charset);
	}

	private void writeElement(ByteArrayOutputStream out, String element)
			throws Exception
	{
		byte[] data = (element == null ? "" : element).getBytes(charset);
		String length = Integer.toString(data.length);
		out.write(Integer.toString(length.length()).getBytes("US-ASCII"));
		out.write(length.getBytes("US-ASCII"));
		out.write(data);
	}

	/**
	 * Returns the value of a key whose value is itself structured data, such
	 * as Postilion:TM, Postilion:MetaData or the Postilion:Token keys.
	 * 
	 * @return the nested structured data, or null if the key is not present
	 */
	public StructuredData getNested(String key) throws Exception
	{
		String value = get(key);
		if (value == null)
			return null;
		StructuredData nested = new StructuredData(charset);
		nested.unpack(value);
		return nested;
	}

	/**
	 * Stores structured data as the value of a key.
	 */
	public void putNested(String key, StructuredData nested) throws Exception
	{
		put(key, nested.toMsg());
	}

	@Override
	public String toString()
	{
		StringBuilder sb = new StringBuilder();
		for (java.util.Map.Entry<String, String> entry : this.entrySet())
		{
			if (sb.length() > 0)
				sb.append(System.getProperty("line.separator"));
			sb.append("[").append(entry.getKey()).append("] = [")
					.append(entry.getValue()).append("]");
		}
		return sb.toString();
	}

}
