package org.bitbucket.openisoj2.postilion.values;

/**
 * PIN capture capability, position 12 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class PinCaptureCapability
{
	/** No PIN capture capability */
	public static final String	_0_NO_PIN_CAPTURE_CAPABILITY	= "0";
	/** Device PIN capture capability unknown */
	public static final String	_1_DEVICE_PIN_CAPTURE_CAPABILITY_UNKNOWN	= "1";
	/** Four characters */
	public static final String	_4_FOUR_CHARACTERS	= "4";
	/** Five characters */
	public static final String	_5_FIVE_CHARACTERS	= "5";
	/** Six characters */
	public static final String	_6_SIX_CHARACTERS	= "6";
	/** Seven characters */
	public static final String	_7_SEVEN_CHARACTERS	= "7";
	/** Eight characters */
	public static final String	_8_EIGHT_CHARACTERS	= "8";
	/** Nine characters */
	public static final String	_9_NINE_CHARACTERS	= "9";
	/** Ten characters */
	public static final String	_A_TEN_CHARACTERS	= "A";
	/** Eleven characters */
	public static final String	_B_ELEVEN_CHARACTERS	= "B";
	/** Twelve characters */
	public static final String	_C_TWELVE_CHARACTERS	= "C";

	private PinCaptureCapability()
	{
	}
}
