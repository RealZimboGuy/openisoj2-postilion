package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 127.16 - Address Verification Result.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class AddressVerificationResult
{
	/** Address matches, postal/ZIP code does not */
	public static final String	_A_ADDRESS_MATCHES_POSTAL_ZIP_CODE_DOES_NOT	= "A";
	/** Error */
	public static final String	_E_ERROR	= "E";
	/** Neither address nor postal/ZIP code matches */
	public static final String	_N_NEITHER_ADDRESS_NOR_POSTAL_ZIP_CODE_MATCHES	= "N";
	/** Retry */
	public static final String	_R_RETRY	= "R";
	/** Unavailable */
	public static final String	_U_UNAVAILABLE	= "U";
	/** Address does not match, postal/ZIP code matches (9 digits) */
	public static final String	_W_ADDRESS_DOES_NOT_MATCH_POSTAL_ZIP_CODE_MATCHES	= "W";
	/** Address and postal/ZIP code matches (9 digits) */
	public static final String	_X_ADDRESS_AND_POSTAL_ZIP_CODE_MATCHES	= "X";
	/** Address and postal/ZIP code matches */
	public static final String	_Y_ADDRESS_AND_POSTAL_ZIP_CODE_MATCHES	= "Y";
	/** Address does not match, postal/ZIP code matches */
	public static final String	_Z_ADDRESS_DOES_NOT_MATCH_POSTAL_ZIP_CODE_MATCHES	= "Z";

	private AddressVerificationResult()
	{
	}
}
