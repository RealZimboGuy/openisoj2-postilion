package org.bitbucket.openisoj2.postilion.values;

/**
 * DCC available indicator, position 2 of field 127.48 (DCC Status Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class DccAvailableIndicator
{
	/** A DCC offer has been retrieved successfully for this transaction. */
	public static final String	_Y_A_DCC_OFFER_HAS_BEEN_RETRIEVED_SUCCESSFULLY_FOR	= "Y";
	/** A DCC offer could not be retrieved for this transaction. */
	public static final String	_N_A_DCC_OFFER_COULD_NOT_BE_RETRIEVED_FOR	= "N";
	/** The flag has not been set. */
	public static final String	_U_THE_FLAG_HAS_NOT_BEEN_SET	= "U";

	private DccAvailableIndicator()
	{
	}
}
