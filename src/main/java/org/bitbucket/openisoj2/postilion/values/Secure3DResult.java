package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 127.30 - 3-D Secure Result.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class Secure3DResult
{
	/** Unable to perform 3-D Secure validation / authentication results invalid */
	public static final String	_0_UNABLE_TO_PERFORM_3_D_SECURE_VALIDATION	= "0";
	/** 3-D Secure validation failed - authentication */
	public static final String	_1_3_D_SECURE_VALIDATION_FAILED_AUTHENTICATION	= "1";
	/** 3-D Secure validation passed - authentication */
	public static final String	_2_3_D_SECURE_VALIDATION_PASSED_AUTHENTICATION	= "2";
	/** 3-D Secure validation passed - attempt */
	public static final String	_3_3_D_SECURE_VALIDATION_PASSED_ATTEMPT	= "3";
	/** 3-D Secure validation failed - attempt */
	public static final String	_4_3_D_SECURE_VALIDATION_FAILED_ATTEMPT	= "4";
	/** 3-D Secure not validated - issuer not participating */
	public static final String	_6_3_D_SECURE_NOT_VALIDATED_ISSUER_NOT_PARTICIPATING	= "6";
	/** 3-D Secure validation failed - attempted at the ACS (Access Control Server) */
	public static final String	_7_3_D_SECURE_VALIDATION_FAILED_ATTEMPTED_AT_ACS	= "7";
	/** 3-D Secure validation passed - attempted at the ACS (Access Control Server) */
	public static final String	_8_3_D_SECURE_VALIDATION_PASSED_ATTEMPTED_AT_ACS	= "8";
	/** 3-D Secure validation failed - attempted during stand-in */
	public static final String	_9_3_D_SECURE_VALIDATION_FAILED_ATTEMPTED_DURING_STAND_IN	= "9";
	/** 3-D Secure validation passed - attempted during stand-in */
	public static final String	_A_3_D_SECURE_VALIDATION_PASSED_ATTEMPTED_DURING_STAND_IN	= "A";
	/** 3-D Secure validation passed - no liability shift */
	public static final String	_B_3_D_SECURE_VALIDATION_PASSED_NO_LIABILITY_SHIFT	= "B";
	/** 3-D Secure not validated - attempt */
	public static final String	_C_3_D_SECURE_NOT_VALIDATED_ATTEMPT	= "C";
	/** 3-D Secure not validated - authentication */
	public static final String	_D_3_D_SECURE_NOT_VALIDATED_AUTHENTICATION	= "D";

	private Secure3DResult()
	{
	}
}
