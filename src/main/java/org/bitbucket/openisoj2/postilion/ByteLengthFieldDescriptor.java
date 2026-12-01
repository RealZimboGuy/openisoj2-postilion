package org.bitbucket.openisoj2.postilion;

import java.nio.charset.Charset;

import org.bitbucket.openisoj2.core.FieldDescriptor;
import org.bitbucket.openisoj2.core.UnpackObject;
import org.bitbucket.openisoj2.core.exceptions.FieldFormatException;
import org.bitbucket.openisoj2.core.fieldvalidator.IFieldValidator;
import org.bitbucket.openisoj2.core.lengthformatters.VariableLengthFormatter;

/**
 * A variable length text field whose length indicator counts the bytes that
 * are packed, not the characters of the value. The two differ as soon as the
 * value holds a character that takes more than one byte in the character set
 * of the field, in which case the standard descriptor writes a length that is
 * too short and the end of the field is lost.
 */
public class ByteLengthFieldDescriptor extends FieldDescriptor
{
	private final Charset	charset;

	public ByteLengthFieldDescriptor(int lengthOfLength, int maxLength,
			IFieldValidator validator, Charset charset) throws Exception
	{
		super(new VariableLengthFormatter(lengthOfLength, maxLength),
				validator, new AsciiFormatter(charset.name()), null, null);
		this.charset = charset;
	}

	@Override
	public int getPackedLenghth(String value) throws Exception
	{
		return lengthFormatter.getLengthOfLengthIndicator()
				+ value.getBytes(charset).length;
	}

	@Override
	public byte[] pack(int fieldNumber, String value) throws Exception
	{
		byte[] data = value.getBytes(charset);
		if (!lengthFormatter.isValidLength(data.length))
			throw new FieldFormatException("" + fieldNumber,
					"The field length is not valid");
		if (!validator.isValid(value))
			throw new FieldFormatException("" + fieldNumber,
					"Invalid value for field");

		int lengthOfLength = lengthFormatter.getLengthOfLengthIndicator();
		byte[] packed = new byte[lengthOfLength + data.length];
		lengthFormatter.pack(packed, data.length, 0);
		System.arraycopy(data, 0, packed, lengthOfLength, data.length);
		return packed;
	}

	@Override
	public UnpackObject unpack(int fieldNumber, byte[] data, int offset)
	{
		int lengthOfLength = lengthFormatter.getLengthOfLengthIndicator();
		int length;
		try
		{
			length = lengthFormatter.getLengthOfField(data, offset);
		}
		catch (Exception ex)
		{
			throw new FieldFormatException("" + fieldNumber,
					"Invalid field format");
		}
		if (!lengthFormatter.isValidLength(length))
			throw new FieldFormatException("" + fieldNumber,
					"Field is too long");
		if (offset + lengthOfLength + length > data.length)
			throw new FieldFormatException("" + fieldNumber,
					"Invalid field format");

		String value = new String(data, offset + lengthOfLength, length,
				charset);
		if (!validator.isValid(value))
			throw new FieldFormatException("" + fieldNumber,
					"Invalid field format");
		return new UnpackObject(value, offset + lengthOfLength + length);
	}
}
