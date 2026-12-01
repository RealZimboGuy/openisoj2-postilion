package org.bitbucket.openisoj2.postilion.values;

/**
 * Cardholder authentication entity, position 9 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardholderAuthenticationEntity
{
	/** Not authenticated */
	public static final String	_0_NOT_AUTHENTICATED	= "0";
	/** Integrated circuit card (ICC) */
	public static final String	_1_INTEGRATED_CIRCUIT_CARD	= "1";
	/** Terminal */
	public static final String	_2_TERMINAL	= "2";
	/** Authorizing agent */
	public static final String	_3_AUTHORIZING_AGENT	= "3";
	/** Merchant */
	public static final String	_4_MERCHANT	= "4";
	/** Other */
	public static final String	_5_OTHER	= "5";

	private CardholderAuthenticationEntity()
	{
	}
}
