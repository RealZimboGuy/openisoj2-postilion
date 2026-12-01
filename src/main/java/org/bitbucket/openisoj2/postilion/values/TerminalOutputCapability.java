package org.bitbucket.openisoj2.postilion.values;

/**
 * Terminal output capability, position 11 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class TerminalOutputCapability
{
	/** Unknown */
	public static final String	_0_UNKNOWN	= "0";
	/** None */
	public static final String	_1_NONE	= "1";
	/** Printing */
	public static final String	_2_PRINTING	= "2";
	/** Display */
	public static final String	_3_DISPLAY	= "3";
	/** Printing and display */
	public static final String	_4_PRINTING_AND_DISPLAY	= "4";

	private TerminalOutputCapability()
	{
	}
}
