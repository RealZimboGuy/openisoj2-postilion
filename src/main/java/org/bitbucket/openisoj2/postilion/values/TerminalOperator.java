package org.bitbucket.openisoj2.postilion.values;

/**
 * Terminal operator, position 13 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class TerminalOperator
{
	/** Customer operated */
	public static final String	_0_CUSTOMER_OPERATED	= "0";
	/** Card acceptor operated */
	public static final String	_1_CARD_ACCEPTOR_OPERATED	= "1";
	/** Administrative */
	public static final String	_2_ADMINISTRATIVE	= "2";

	private TerminalOperator()
	{
	}
}
