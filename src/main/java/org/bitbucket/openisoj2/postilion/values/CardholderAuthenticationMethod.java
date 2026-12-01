package org.bitbucket.openisoj2.postilion.values;

/**
 * Cardholder authentication method, position 8 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardholderAuthenticationMethod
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
	/** Manual */
	public static final String	_5_MANUAL	= "5";
	/** Other */
	public static final String	_6_OTHER	= "6";
	/** Consumer device cardholder verification */
	public static final String	_9_CONSUMER_DEVICE_CARDHOLDER_VERIFICATION	= "9";
	/** Unknown */
	public static final String	_A_UNKNOWN	= "A";
	/** Consumer device cardholder verification with code */
	public static final String	_B_CONSUMER_DEVICE_CARDHOLDER_VERIFICATION_WITH_CODE	= "B";
	/** Consumer device cardholder verification with pattern */
	public static final String	_C_CONSUMER_DEVICE_CARDHOLDER_VERIFICATION_WITH_PATTERN	= "C";
	/** Consumer device cardholder verification with biometric */
	public static final String	_D_CONSUMER_DEVICE_CARDHOLDER_VERIFICATION_WITH_BIOMETRIC	= "D";

	private CardholderAuthenticationMethod()
	{
	}
}
