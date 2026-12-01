package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 127.27 - Card Verification Result.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class CardVerificationResult
{
	/** Dynamic CVV not verified - ATC outside allowed range */
	public static final String	_A_DYNAMIC_CVV_NOT_VERIFIED_ATC_OUTSIDE_ALLOWED_RANGE	= "A";
	/** Dynamic CVV not verified - ATC replay */
	public static final String	_B_DYNAMIC_CVV_NOT_VERIFIED_ATC_REPLAY	= "B";
	/** Dynamic CVV not verified - invalid unpredictable number */
	public static final String	_E_DYNAMIC_CVV_NOT_VERIFIED_INVALID_UNPREDICTABLE_NUMBER	= "E";
	/** CVV2 valid (match) */
	public static final String	_M_CVV2_VALID	= "M";
	/** CVV2 invalid (non-match) */
	public static final String	_N_CVV2_INVALID	= "N";
	/** Unable to process CVV2 */
	public static final String	_P_UNABLE_TO_PROCESS_CVV2	= "P";
	/** Issuer unregistered to process CVV2 */
	public static final String	_U_ISSUER_UNREGISTERED_TO_PROCESS_CVV2	= "U";
	/** Unable to process CVV/iCVV or dynamic CVV */
	public static final String	_V_UNABLE_TO_PROCESS_CVV_ICVV_OR_DYNAMIC_CVV	= "V";
	/** CVV/iCVV or dynamic CVV valid */
	public static final String	_X_CVV_ICVV_OR_DYNAMIC_CVV_VALID	= "X";
	/** CVV/iCVV or dynamic CVV invalid */
	public static final String	_Y_CVV_ICVV_OR_DYNAMIC_CVV_INVALID	= "Y";

	private CardVerificationResult()
	{
	}
}
