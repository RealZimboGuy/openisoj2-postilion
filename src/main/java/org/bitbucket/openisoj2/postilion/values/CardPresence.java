package org.bitbucket.openisoj2.postilion.values;

/**
 * Card presence, position 6 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardPresence
{
	/** Card not present */
	public static final String	_0_CARD_NOT_PRESENT	= "0";
	/** Card present */
	public static final String	_1_CARD_PRESENT	= "1";

	private CardPresence()
	{
	}
}
