package org.bitbucket.openisoj2.postilion.values;

/**
 * PIN entry capability, position 3 of field 22 (POS Entry Mode).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class PinEntryCapability
{
	/** Unknown */
	public static final String	_0_UNKNOWN	= "0";
	/** Terminal can accept PINs */
	public static final String	_1_TERMINAL_CAN_ACCEPT_PINS	= "1";
	/** Terminal can not accept PINs */
	public static final String	_2_TERMINAL_CAN_NOT_ACCEPT_PINS	= "2";

	private PinEntryCapability()
	{
	}
}
