package org.bitbucket.openisoj2.postilion.values;

/**
 * CVV2 availability indicator, position 1 of field 127.38 (Additional POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class Cvv2AvailabilityIndicator
{
	/** CVV2 value not provided by merchant */
	public static final String	_0_CVV2_VALUE_NOT_PROVIDED_BY_MERCHANT	= "0";
	/** CVV2 value is present, but illegible */
	public static final String	_2_CVV2_VALUE_IS_PRESENT_BUT_ILLEGIBLE	= "2";
	/** No CVV2 value on card */
	public static final String	_9_NO_CVV2_VALUE_ON_CARD	= "9";

	private Cvv2AvailabilityIndicator()
	{
	}
}
