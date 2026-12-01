package org.bitbucket.openisoj2.postilion.values;

/**
 * PAN entry mode, positions 1 - 2 of field 22 (POS Entry Mode).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class PanEntryMode
{
	/** Unknown */
	public static final String	_00_UNKNOWN	= "00";
	/** Manual (i.e. via key pad) */
	public static final String	_01_MANUAL	= "01";
	/** Magnetic stripe (possibly constructed manually). CVV may be missing or unreliable. (Note: CVV checking may not be possible, but it should be attempted if CVV is present.) */
	public static final String	_02_MAGNETIC_STRIPE	= "02";
	/** Bar code */
	public static final String	_03_BAR_CODE	= "03";
	/** OCR */
	public static final String	_04_OCR	= "04";
	/** Integrated circuit card (ICC). CVV can be checked. */
	public static final String	_05_INTEGRATED_CIRCUIT_CARD	= "05";
	/** Auto entry via contactless integrated circuit card (ICC) */
	public static final String	_07_AUTO_ENTRY_VIA_CONTACTLESS_INTEGRATED_CIRCUIT_CARD	= "07";
	/** Auto entry via server */
	public static final String	_82_AUTO_ENTRY_VIA_SERVER	= "82";
	/** Magnetic stripe as read from track 2. CVV can be checked. */
	public static final String	_90_MAGNETIC_STRIPE_AS_READ_FROM_TRACK_2	= "90";
	/** Auto entry via contactless magnetic stripe */
	public static final String	_91_AUTO_ENTRY_VIA_CONTACTLESS_MAGNETIC_STRIPE	= "91";
	/** Integrated circuit card (ICC). CVV may be missing or unreliable. (Note: CVV checking may not be possible, but it should be attempted if CVV is present.) */
	public static final String	_95_INTEGRATED_CIRCUIT_CARD	= "95";
	/** Same as original transaction (Note: Only valid for a transaction linked to a previous transaction, where it is not financially related to the previous transaction.) */
	public static final String	_99_SAME_AS_ORIGINAL_TRANSACTION	= "99";

	private PanEntryMode()
	{
	}
}
