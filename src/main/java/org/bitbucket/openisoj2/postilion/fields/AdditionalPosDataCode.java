package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.38 - Additional POS Data Code (an..99, LLVAR).
 * <p>
 * Extends the POS Data Code field. It currently holds one subfield; the
 * field is variable length so that more can be added, and any positions
 * after the first are kept as they were received.
 */
public class AdditionalPosDataCode
{
	private String	cvv2AvailabilityIndicator;
	private String	remainder	= "";

	public AdditionalPosDataCode()
	{
	}

	public AdditionalPosDataCode(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.cvv2AvailabilityIndicator = FixedLayout.part(data, 0, 1);
		this.remainder = data != null && data.length() > 1 ? data.substring(1)
				: "";
	}

	public String toMsg()
	{
		return FixedLayout.left("cvv2AvailabilityIndicator",
				cvv2AvailabilityIndicator, 1) + remainder;
	}

	/**
	 * The CVV2 availability indicator (position 1), see
	 * org.bitbucket.openisoj2.postilion.values.Cvv2AvailabilityIndicator.
	 */
	public String getCvv2AvailabilityIndicator()
	{
		return cvv2AvailabilityIndicator;
	}

	public void setCvv2AvailabilityIndicator(String cvv2AvailabilityIndicator)
	{
		this.cvv2AvailabilityIndicator = cvv2AvailabilityIndicator;
	}

	/** Positions 2 onwards, which the specification does not yet define. */
	public String getRemainder()
	{
		return remainder;
	}

	public void setRemainder(String remainder)
	{
		this.remainder = remainder == null ? "" : remainder;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
