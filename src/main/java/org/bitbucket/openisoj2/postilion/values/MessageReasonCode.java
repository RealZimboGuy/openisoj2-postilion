package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 56 - Message Reason Code.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class MessageReasonCode
{
	/** Stand-in processing at the card issuer's option */
	public static final String	_1000_STAND_IN_PROCESSING_AT_THE_CARD_ISSUERS_OPTION	= "1000";
	/** Card issuer unavailable */
	public static final String	_1003_CARD_ISSUER_UNAVAILABLE	= "1003";
	/** Under floor limit */
	public static final String	_1006_UNDER_FLOOR_LIMIT	= "1006";
	/** PIN related failure */
	public static final String	_1376_PIN_RELATED_FAILURE	= "1376";
	/** Change dispensed */
	public static final String	_1377_CHANGE_DISPENSED	= "1377";
	/** IOU receipt printed */
	public static final String	_1378_IOU_RECEIPT_PRINTED	= "1378";
	/** Manual adjustment required to correct invalid field(s) */
	public static final String	_1379_MANUAL_ADJUSTMENT_REQUIRED_TO_CORRECT_INVALID_FIELD	= "1379";
	/** Acquirer voice authorization for fallback EMV transaction */
	public static final String	_1380_ACQUIRER_VOICE_AUTHORIZATION_FOR_FALLBACK_EMV_TRANSACTION	= "1380";
	/** Forced transaction acceptance */
	public static final String	_1381_FORCED_TRANSACTION_ACCEPTANCE	= "1381";
	/** EMV approved after online (cryptogram delivery to host) */
	public static final String	_1382_EMV_APPROVED_AFTER_ONLINE	= "1382";
	/** Decline due to payment fraud service block */
	public static final String	_1383_DECLINE_DUE_TO_PAYMENT_FRAUD_SERVICE_BLOCK	= "1383";
	/** VTP command */
	public static final String	_1384_VTP_COMMAND	= "1384";
	/** Over floor limit */
	public static final String	_1510_OVER_FLOOR_LIMIT	= "1510";
	/** Negative card */
	public static final String	_1800_NEGATIVE_CARD	= "1800";
	/** Customer cancellation */
	public static final String	_4000_CUSTOMER_CANCELLATION	= "4000";
	/** Unspecified, no action taken */
	public static final String	_4001_UNSPECIFIED_NO_ACTION_TAKEN	= "4001";
	/** Completed partially */
	public static final String	_4004_COMPLETED_PARTIALLY	= "4004";
	/** Unable to deliver message to point-of-service */
	public static final String	_4013_UNABLE_TO_DELIVER_MESSAGE_TO_POINT_OF_SERVICE	= "4013";
	/** Suspected malfunction / No cash dispensed */
	public static final String	_4017_SUSPECTED_MALFUNCTION_NO_CASH_DISPENSED	= "4017";
	/** Invalid response, no action taken. */
	public static final String	_4020_INVALID_RESPONSE_NO_ACTION_TAKEN	= "4020";
	/** Timeout waiting for response */
	public static final String	_4021_TIMEOUT_WAITING_FOR_RESPONSE	= "4021";
	/** Timeout waiting for host response advice response */
	public static final String	_4022_TIMEOUT_WAITING_FOR_HOST_RESPONSE_ADVICE_RESPONSE	= "4022";
	/** Invalid CVV2 */
	public static final String	_4351_INVALID_CVV2	= "4351";
	/** Invalid address */
	public static final String	_4352_INVALID_ADDRESS	= "4352";
	/** Merchant cancellation */
	public static final String	_4353_MERCHANT_CANCELLATION	= "4353";
	/** Blocked device */
	public static final String	_4354_BLOCKED_DEVICE	= "4354";
	/** Device unidentifiable */
	public static final String	_4355_DEVICE_UNIDENTIFIABLE	= "4355";
	/** Decryption failure */
	public static final String	_4356_DECRYPTION_FAILURE	= "4356";
	/** Unexpected transaction data */
	public static final String	_4357_UNEXPECTED_TRANSACTION_DATA	= "4357";
	/** Approved transaction declined after risk analysis */
	public static final String	_4358_APPROVED_TRANSACTION_DECLINED_AFTER_RISK_ANALYSIS	= "4358";
	/** Approved transaction declined after Postcard response risk analysis */
	public static final String	_4359_APPROVED_TRANSACTION_DECLINED_AFTER_POSTCARD_RESPONSE_RISK_ANALYSIS	= "4359";
	/** Lost card */
	public static final String	_3000_LOST_CARD	= "3000";
	/** Stolen card */
	public static final String	_3001_STOLEN_CARD	= "3001";
	/** Undelivered card */
	public static final String	_3002_UNDELIVERED_CARD	= "3002";
	/** Counterfeit card */
	public static final String	_3003_COUNTERFEIT_CARD	= "3003";
	/** Lost PIN */
	public static final String	_3700_LOST_PIN	= "3700";
	/** Card lost */
	public static final String	_1801_CARD_LOST	= "1801";
	/** Card stolen */
	public static final String	_1802_CARD_STOLEN	= "1802";

	private MessageReasonCode()
	{
	}
}
