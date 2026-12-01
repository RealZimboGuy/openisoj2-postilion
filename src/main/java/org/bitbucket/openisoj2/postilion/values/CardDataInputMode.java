package org.bitbucket.openisoj2.postilion.values;

/**
 * Card data input mode, position 7 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardDataInputMode
{
	/** Unknown */
	public static final String	_0_UNKNOWN	= "0";
	/** Manual, no terminal */
	public static final String	_1_MANUAL_NO_TERMINAL	= "1";
	/** Magnetic stripe */
	public static final String	_2_MAGNETIC_STRIPE	= "2";
	/** Bar code */
	public static final String	_3_BAR_CODE	= "3";
	/** OCR */
	public static final String	_4_OCR	= "4";
	/** Integrated circuit card (ICC) */
	public static final String	_5_INTEGRATED_CIRCUIT_CARD	= "5";
	/** Key entry */
	public static final String	_6_KEY_ENTRY	= "6";
	/** Contactless integrated circuit card (ICC) */
	public static final String	_7_CONTACTLESS_INTEGRATED_CIRCUIT_CARD	= "7";
	/** Contactless magnetic stripe */
	public static final String	_8_CONTACTLESS_MAGNETIC_STRIPE	= "8";

	private CardDataInputMode()
	{
	}
}
