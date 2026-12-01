package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 127.37 - Extended Response Code.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class ExtendedResponseCode
{
	/** Configuration out of date. Used by the sink in 0110 or 0210 declined responses. */
	public static final String	_1004_CONFIGURATION_OUT_OF_DATE	= "1004";
	/** Fleet Transaction Invalid ID Number. */
	public static final String	_1501_FLEET_INVALID_ID_NUMBER	= "1501";
	/** Fleet Transaction Invalid Driver Number. */
	public static final String	_1502_FLEET_INVALID_DRIVER_NUMBER	= "1502";
	/** Fleet Transaction Invalid Vehicle Number. */
	public static final String	_1503_FLEET_INVALID_VEHICLE_NUMBER	= "1503";
	/** Issuer Requires PIN (SCA). */
	public static final String	_1600_ISSUER_REQUIRES_PIN	= "1600";
	/** PIN (SCA) Requested; Online PIN not supported. */
	public static final String	_1601_PIN_REQUESTED_ONLINE_PIN_NOT_SUPPORTED	= "1601";
	/** SCA Exemption Is Invalid. */
	public static final String	_1602_SCA_EXEMPTION_IS_INVALID	= "1602";
	/** Contactless Fallback to Chip Contact. */
	public static final String	_1610_CONTACTLESS_FALLBACK_TO_CHIP_CONTACT	= "1610";
	/** Verification data failed. */
	public static final String	_1611_VERIFICATION_DATA_FAILED	= "1611";
	/** National ID mismatch. */
	public static final String	_1612_NATIONAL_ID_MISMATCH	= "1612";
	/** Blocked, first used or special condition. */
	public static final String	_1613_BLOCKED_FIRST_USED_OR_SPECIAL_CONDITION	= "1613";
	/** Anticipated amount exceeds the account limit or available funds. */
	public static final String	_1614_ANTICIPATED_AMOUNT_EXCEEDS_LIMIT_OR_FUNDS	= "1614";
	/** A reversal advice (0420) was generated for the purpose of reversing an authorization overage. */
	public static final String	_4000_AUTHORIZATION_OVERAGE_REVERSAL	= "4000";
	/** An on-demand cutover request was received as an 0500 message which is currently unsupported. */
	public static final String	_5000_ON_DEMAND_CUTOVER_0500_UNSUPPORTED	= "5000";
	/** An error occurred while processing the on-demand cutover request. */
	public static final String	_5001_ON_DEMAND_CUTOVER_ERROR	= "5001";
	/** An on-demand cutover request was received from a Source node with a different reconciliation granularity than the Sink node. */
	public static final String	_5002_ON_DEMAND_CUTOVER_GRANULARITY_MISMATCH	= "5002";
	/** An on-demand cutover request was received from a Sink node, which is not supported. */
	public static final String	_5003_ON_DEMAND_CUTOVER_FROM_SINK_UNSUPPORTED	= "5003";
	/** Used by upstream entities to indicate that downstream entities should no longer send retry requests. */
	public static final String	_8000_STOP_SENDING_RETRY_REQUESTS	= "8000";
	/** A host response required advice was processed as a normal advice. */
	public static final String	_9166_HOST_RESPONSE_ADVICE_PROCESSED_AS_NORMAL_ADVICE	= "9166";
	/** A repeat duplicate message for a host-response advice was received while the original advice is still in-flight. */
	public static final String	_9167_HOST_RESPONSE_ADVICE_DUPLICATE_WHILE_IN_FLIGHT	= "9167";
	/** Transaction Manager was unable to deliver a host-response advice due to a timeout, with the transmission limit exceeded. */
	public static final String	_9168_HOST_RESPONSE_ADVICE_DELIVERY_TIMEOUT	= "9168";
	/** A declined host-response advice was received from the Source Node and is answered with a format error. */
	public static final String	_9169_HOST_RESPONSE_ADVICE_DECLINED_FORMAT_ERROR	= "9169";
	/** Transaction Manager declined a host response required advice it loaded from the database. */
	public static final String	_9170_HOST_RESPONSE_ADVICE_DECLINED_ON_LOAD	= "9170";
	/** The original of a linked host response required advice could not be found and the active link is offline. */
	public static final String	_9171_HOST_RESPONSE_ADVICE_ORIGINAL_NOT_FOUND_LINK_OFFLINE	= "9171";
	/** Deprecated. */
	public static final String	_9172_DEPRECATED	= "9172";
	/** The original of a linked request could not be found in the local database and the active link is offline. */
	public static final String	_9173_ORIGINAL_NOT_FOUND_LINK_OFFLINE	= "9173";
	/** The original of a linked request could not be found and the partner server(s) timed out. */
	public static final String	_9174_ORIGINAL_NOT_FOUND_PARTNER_TIMEOUT	= "9174";
	/** The response is due to a timeout between the acquirer and the acquiring application. Only used with response code 91. */
	public static final String	_9175_ACQUIRER_APPLICATION_TIMEOUT	= "9175";
	/** A request was declined to protect against an excessive load on the internal central processing queue. */
	public static final String	_9191_DECLINED_EXCESSIVE_LOAD	= "9191";
	/** The request message has timed out while waiting for a response from the sink node. */
	public static final String	_9192_TIMED_OUT_WAITING_FOR_RESPONSE	= "9192";
	/** No response is sent as a reversal advice was received while the request was still in-flight. */
	public static final String	_9193_REVERSED_WHILE_IN_FLIGHT	= "9193";
	/** A response has been sent as a result of an invalid duplicate transaction. */
	public static final String	_9194_INVALID_DUPLICATE_TRANSACTION	= "9194";
	/** A linked request was declined because external processing is incomplete for the original transaction. */
	public static final String	_9195_EXTERNAL_PROCESSING_INCOMPLETE_FOR_ORIGINAL	= "9195";
	/** A response was sent for a duplicate advice where the original advice was declined with response code 91 or 96. */
	public static final String	_9196_DUPLICATE_OF_DECLINED_ADVICE	= "9196";
	/** A reversal request was declined because the original transaction is in a closed batch. */
	public static final String	_9197_REVERSAL_DECLINED_ORIGINAL_IN_CLOSED_BATCH	= "9197";
	/** A reversal request was declined because the original transaction has already been cancelled. */
	public static final String	_9198_REVERSAL_DECLINED_ORIGINAL_ALREADY_CANCELLED	= "9198";
	/** A financial completion is declined because the original transaction has already been completed. */
	public static final String	_9199_COMPLETION_DECLINED_ALREADY_COMPLETED	= "9199";
	/** A token or token data could not be found. */
	public static final String	_9200_TOKEN_NOT_FOUND	= "9200";
	/** The token server or service is not available. */
	public static final String	_9201_TOKEN_SERVER_NOT_AVAILABLE	= "9201";
	/** A token operation failure occurred while processing the request. */
	public static final String	_9202_TOKEN_OPERATION_FAILURE	= "9202";
	/** The token request is invalid. */
	public static final String	_9203_TOKEN_REQUEST_INVALID	= "9203";
	/** A token server or NID error occurred while processing the request. */
	public static final String	_9204_TOKEN_SERVER_OR_NID_ERROR	= "9204";
	/** The requested token operation is not permitted. */
	public static final String	_9205_TOKEN_OPERATION_NOT_PERMITTED	= "9205";
	/** A BIN could not be found. */
	public static final String	_9210_BIN_NOT_FOUND	= "9210";
	/** The request could not be made to the BIN service or server. */
	public static final String	_9211_BIN_SERVICE_UNREACHABLE	= "9211";
	/** The BIN lookup request was not successful due to a client side error. */
	public static final String	_9212_BIN_LOOKUP_CLIENT_ERROR	= "9212";
	/** A message could not be processed due to a database error. */
	public static final String	_9220_DATABASE_ERROR	= "9220";
	/** A message could not be processed due to a software failure. */
	public static final String	_9221_SOFTWARE_FAILURE	= "9221";
	/** An exception occurred before the transaction object had been constructed and a 96 response code is being sent downstream. */
	public static final String	_9222_EXCEPTION_BEFORE_TRANSACTION_CONSTRUCTED	= "9222";

	private ExtendedResponseCode()
	{
	}
}
