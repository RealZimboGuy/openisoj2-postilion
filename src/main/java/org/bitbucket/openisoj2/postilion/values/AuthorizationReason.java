package org.bitbucket.openisoj2.postilion.values;

/**
 * Authorization reason, position 1 of field 127.6 (Authorization Profile).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class AuthorizationReason
{
	/** Unknown. */
	public static final String	_0_UNKNOWN	= "0";
	/** The transaction was authorized by the card issuer. */
	public static final String	_1_AUTHORIZED_BY_CARD_ISSUER	= "1";
	/** Online stand-in. The transaction amount was below the local limits. */
	public static final String	_2_ONLINE_STAND_IN	= "2";
	/** Timeout stand-in. The Sink Node did not respond to a request. */
	public static final String	_3_TIMEOUT_STAND_IN	= "3";
	/** Offline stand-in. The Sink Node was not available. */
	public static final String	_4_OFFLINE_STAND_IN	= "4";
	/** The transaction was authorized by Visa. */
	public static final String	_9_AUTHORIZED_BY_VISA	= "9";
	/** Declined by the Sink Node, not sent to the remote entity. This is not forwarded to the Source Node. */
	public static final String	_A_DECLINED_BY_SINK_NODE_NOT_SENT	= "A";
	/** Declined by the Sink Node after an approved response was received from the remote entity. This is not forwarded to the Source Node. */
	public static final String	_B_DECLINED_BY_SINK_NODE_AFTER_APPROVAL	= "B";

	private AuthorizationReason()
	{
	}
}
