package org.bitbucket.openisoj2.postilion.values;

/**
 * Card data output capability, position 10 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardDataOutputCapability
{
	/** Unknown */
	public static final String	_0_UNKNOWN	= "0";
	/** None */
	public static final String	_1_NONE	= "1";
	/** Magnetic stripe write */
	public static final String	_2_MAGNETIC_STRIPE_WRITE	= "2";
	/** Integrated circuit card (ICC) */
	public static final String	_3_INTEGRATED_CIRCUIT_CARD	= "3";

	private CardDataOutputCapability()
	{
	}
}
