package org.bitbucket.openisoj2.postilion.values;

/**
 * Operating environment, position 4 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class OperatingEnvironment
{
	/** No terminal used */
	public static final String	_0_NO_TERMINAL_USED	= "0";
	/** On premises of card acceptor, attended */
	public static final String	_1_ON_PREMISES_OF_CARD_ACCEPTOR_ATTENDED	= "1";
	/** On premises of card acceptor, unattended */
	public static final String	_2_ON_PREMISES_OF_CARD_ACCEPTOR_UNATTENDED	= "2";
	/** Off premises of card acceptor, attended */
	public static final String	_3_OFF_PREMISES_OF_CARD_ACCEPTOR_ATTENDED	= "3";
	/** Off premises of card acceptor, unattended */
	public static final String	_4_OFF_PREMISES_OF_CARD_ACCEPTOR_UNATTENDED	= "4";
	/** On premises of cardholder, unattended */
	public static final String	_5_ON_PREMISES_OF_CARDHOLDER_UNATTENDED	= "5";

	private OperatingEnvironment()
	{
	}
}
