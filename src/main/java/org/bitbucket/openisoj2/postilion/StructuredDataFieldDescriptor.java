package org.bitbucket.openisoj2.postilion;

import java.nio.charset.Charset;

import org.bitbucket.openisoj2.core.UnpackObject;
import org.bitbucket.openisoj2.core.exceptions.FieldFormatException;
import org.bitbucket.openisoj2.core.fieldvalidator.FieldValidators;

/**
 * Field 127.22 - Structured data (ans..99999, LLLLLVAR).
 * <p>
 * Besides the standard 5 digit length indicator this supports the extended
 * length format that is used when the data is longer than 99999 bytes. The
 * length indicator is then packed as five 0xFF bytes, a one digit count of
 * the length digits, and the length.
 */
public class StructuredDataFieldDescriptor extends ByteLengthFieldDescriptor
{
	private static final int	STANDARD_MAX_LENGTH	= 99999;
	private static final int	EXTENDED_MAX_LENGTH	= 999999999;

	private final Charset		charset;

	public StructuredDataFieldDescriptor(Charset charset) throws Exception
	{
		super(5, STANDARD_MAX_LENGTH, FieldValidators.getNone(), charset);
		this.charset = charset;
	}

	@Override
	public int getPackedLenghth(String value) throws Exception
	{
		int length = value.getBytes(charset).length;
		if (length <= STANDARD_MAX_LENGTH)
			return 5 + length;
		return 5 + 1 + Integer.toString(length).length() + length;
	}

	@Override
	public byte[] pack(int fieldNumber, String value) throws Exception
	{
		byte[] data = value.getBytes(charset);
		if (data.length <= STANDARD_MAX_LENGTH)
			return super.pack(fieldNumber, value);
		if (data.length > EXTENDED_MAX_LENGTH)
			throw new FieldFormatException("" + fieldNumber,
					"The field length is not valid");

		String length = Integer.toString(data.length);
		byte[] packed = new byte[5 + 1 + length.length() + data.length];
		for (int i = 0; i < 5; i++)
			packed[i] = (byte) 0xff;
		packed[5] = (byte) ('0' + length.length());
		for (int i = 0; i < length.length(); i++)
			packed[6 + i] = (byte) length.charAt(i);
		System.arraycopy(data, 0, packed, 6 + length.length(), data.length);
		return packed;
	}

	@Override
	public UnpackObject unpack(int fieldNumber, byte[] data, int offset)
	{
		boolean extended = offset + 6 <= data.length;
		for (int i = 0; extended && i < 5; i++)
			extended = (data[offset + i] & 0xff) == 0xff;
		if (!extended)
			return super.unpack(fieldNumber, data, offset);

		int lengthOfLength = data[offset + 5] - '0';
		int start = offset + 6 + lengthOfLength;
		if (lengthOfLength < 1 || lengthOfLength > 9 || start > data.length)
			throw new FieldFormatException("" + fieldNumber,
					"Invalid field format");
		int length = 0;
		for (int i = offset + 6; i < start; i++)
		{
			int digit = data[i] - '0';
			if (digit < 0 || digit > 9)
				throw new FieldFormatException("" + fieldNumber,
						"Invalid field format");
			length = length * 10 + digit;
		}
		if (start + length > data.length)
			throw new FieldFormatException("" + fieldNumber,
					"Invalid field format");
		return new UnpackObject(new String(data, start, length, charset),
				start + length);
	}
}
