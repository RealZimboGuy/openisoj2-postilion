package org.bitbucket.openisoj2.postilion.values;

/**
 * DCC accepted indicator, position 3 of field 127.48 (DCC Status Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class DccAcceptedIndicator
{
	/** The DCC offer has been accepted for this transaction. For a sale transaction, this indicates that the cardholder has accepted the DCC offer. For a refund, this indicates that the merchant is using the DCC rates returned for the transaction. */
	public static final String	_Y_THE_DCC_OFFER_HAS_BEEN_ACCEPTED_FOR_THIS	= "Y";
	/** The DCC offer has not been accepted. */
	public static final String	_N_THE_DCC_OFFER_HAS_NOT_BEEN_ACCEPTED	= "N";
	/** The flag has not been set. */
	public static final String	_U_THE_FLAG_HAS_NOT_BEEN_SET	= "U";

	private DccAcceptedIndicator()
	{
	}
}
