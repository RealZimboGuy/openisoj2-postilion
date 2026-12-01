package org.bitbucket.openisoj2.postilion.values;

/**
 * DCC allowed indicator, position 1 of field 127.48 (DCC Status Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class DccAllowedIndicator
{
	/** DCC is allowed for this transaction. */
	public static final String	_Y_DCC_IS_ALLOWED_FOR_THIS_TRANSACTION	= "Y";
	/** DCC is not allowed for this transaction. */
	public static final String	_N_DCC_IS_NOT_ALLOWED_FOR_THIS_TRANSACTION	= "N";
	/** The flag has not been set. */
	public static final String	_U_THE_FLAG_HAS_NOT_BEEN_SET	= "U";

	private DccAllowedIndicator()
	{
	}
}
