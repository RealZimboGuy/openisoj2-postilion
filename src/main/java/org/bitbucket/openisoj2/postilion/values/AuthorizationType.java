package org.bitbucket.openisoj2.postilion.values;

/**
 * Authorization type, position 2 of field 127.6 (Authorization Profile).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class AuthorizationType
{
	/** Unknown. */
	public static final String	_0_UNKNOWN	= "0";
	/** Transaction authorized against cardholder record at card issuer. */
	public static final String	_1_TRANSACTION_AUTHORIZED_AGAINST_CARDHOLDER_RECORD_AT_CARD_ISSUER	= "1";
	/** Transaction authorized using card issuer limits. */
	public static final String	_2_TRANSACTION_AUTHORIZED_USING_CARD_ISSUER_LIMITS	= "2";
	/** Transaction authorized using card acceptor (merchant) limits. */
	public static final String	_3_TRANSACTION_AUTHORIZED_USING_CARD_ACCEPTOR	= "3";
	/** Transaction authorized using card issuer balances. */
	public static final String	_4_TRANSACTION_AUTHORIZED_USING_CARD_ISSUER_BALANCES	= "4";
	/** Authorized using card issuer velocity limits. */
	public static final String	_5_AUTHORIZED_USING_CARD_ISSUER_VELOCITY_LIMITS	= "5";
	/** Transaction authorized at the source due to merchant override. */
	public static final String	_6_TRANSACTION_AUTHORIZED_AT_THE_SOURCE_DUE_TO_MERCHANT	= "6";

	private AuthorizationType()
	{
	}
}
