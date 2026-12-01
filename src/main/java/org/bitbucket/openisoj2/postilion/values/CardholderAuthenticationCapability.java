package org.bitbucket.openisoj2.postilion.values;

/**
 * Cardholder authentication capability, position 2 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardholderAuthenticationCapability
{
	/** No electronic authentication */
	public static final String	_0_NO_ELECTRONIC_AUTHENTICATION	= "0";
	/** PIN */
	public static final String	_1_PIN	= "1";
	/** Electronic signature analysis */
	public static final String	_2_ELECTRONIC_SIGNATURE_ANALYSIS	= "2";
	/** Biometrics */
	public static final String	_3_BIOMETRICS	= "3";
	/** Biographic */
	public static final String	_4_BIOGRAPHIC	= "4";
	/** Electronic authentication inoperative */
	public static final String	_5_ELECTRONIC_AUTHENTICATION_INOPERATIVE	= "5";
	/** Other */
	public static final String	_6_OTHER	= "6";

	private CardholderAuthenticationCapability()
	{
	}
}
