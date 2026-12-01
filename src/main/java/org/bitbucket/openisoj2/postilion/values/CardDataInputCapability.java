package org.bitbucket.openisoj2.postilion.values;

/**
 * Card data input capability, position 1 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardDataInputCapability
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
	/** Magnetic stripe, key entry and integrated circuit card (ICC) */
	public static final String	_5_MAGNETIC_STRIPE_KEY_ENTRY_AND_INTEGRATED_CIRCUIT_CARD	= "5";
	/** Key entry */
	public static final String	_6_KEY_ENTRY	= "6";
	/** Magnetic stripe and key entry */
	public static final String	_7_MAGNETIC_STRIPE_AND_KEY_ENTRY	= "7";
	/** Magnetic stripe and integrated circuit card (ICC) */
	public static final String	_8_MAGNETIC_STRIPE_AND_INTEGRATED_CIRCUIT_CARD	= "8";
	/** Integrated circuit card (ICC) */
	public static final String	_9_INTEGRATED_CIRCUIT_CARD	= "9";
	/** Contact and contactless entry, magnetic stripe and integrated circuit card (ICC) and key entry */
	public static final String	_A_CONTACT_AND_CONTACTLESS_ENTRY_MAGNETIC_STRIPE_AND_INTEGRATED	= "A";
	/** Contactless magnetic stripe */
	public static final String	_B_CONTACTLESS_MAGNETIC_STRIPE	= "B";
	/** Contactless integrated circuit card (ICC), contact ICC, magnetic stripe and key entry */
	public static final String	_C_CONTACTLESS_INTEGRATED_CIRCUIT_CARD	= "C";

	private CardDataInputCapability()
	{
	}
}
