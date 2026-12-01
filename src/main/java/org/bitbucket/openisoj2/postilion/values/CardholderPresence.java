package org.bitbucket.openisoj2.postilion.values;

/**
 * Cardholder presence, position 5 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardholderPresence
{
	/** Cardholder present */
	public static final String	_0_CARDHOLDER_PRESENT	= "0";
	/** Cardholder not present, unspecified */
	public static final String	_1_CARDHOLDER_NOT_PRESENT_UNSPECIFIED	= "1";
	/** Cardholder not present, mail order */
	public static final String	_2_CARDHOLDER_NOT_PRESENT_MAIL_ORDER	= "2";
	/** Cardholder not present, telephone */
	public static final String	_3_CARDHOLDER_NOT_PRESENT_TELEPHONE	= "3";
	/** Cardholder not present, standing authorization/recurring transaction */
	public static final String	_4_CARDHOLDER_NOT_PRESENT_STANDING_AUTHORIZATION_RECURRING_TRANSACTION	= "4";
	/** Cardholder not present, electronic order */
	public static final String	_5_CARDHOLDER_NOT_PRESENT_ELECTRONIC_ORDER	= "5";

	private CardholderPresence()
	{
	}
}
