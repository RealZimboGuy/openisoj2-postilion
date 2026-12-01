package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 39 - Response Code.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class ResponseCode
{
	/** Approved or completed successfully */
	public static final String	_00_APPROVED_OR_COMPLETED_SUCCESSFULLY	= "00";
	/** Refer to card issuer */
	public static final String	_01_REFER_TO_CARD_ISSUER	= "01";
	/** Refer to card issuer, special condition */
	public static final String	_02_REFER_TO_CARD_ISSUER_SPECIAL_CONDITION	= "02";
	/** Invalid merchant */
	public static final String	_03_INVALID_MERCHANT	= "03";
	/** Pick-up card */
	public static final String	_04_PICK_UP_CARD	= "04";
	/** Do not honor */
	public static final String	_05_DO_NOT_HONOR	= "05";
	/** Error */
	public static final String	_06_ERROR	= "06";
	/** Pick-up card, special condition */
	public static final String	_07_PICK_UP_CARD_SPECIAL_CONDITION	= "07";
	/** Honor with identification */
	public static final String	_08_HONOR_WITH_IDENTIFICATION	= "08";
	/** Request in progress */
	public static final String	_09_REQUEST_IN_PROGRESS	= "09";
	/** Approved, partial */
	public static final String	_10_APPROVED_PARTIAL	= "10";
	/** Approved, VIP */
	public static final String	_11_APPROVED_VIP	= "11";
	/** Invalid transaction */
	public static final String	_12_INVALID_TRANSACTION	= "12";
	/** Invalid amount */
	public static final String	_13_INVALID_AMOUNT	= "13";
	/** Invalid card number */
	public static final String	_14_INVALID_CARD_NUMBER	= "14";
	/** No such issuer */
	public static final String	_15_NO_SUCH_ISSUER	= "15";
	/** Approved, update track 3 */
	public static final String	_16_APPROVED_UPDATE_TRACK_3	= "16";
	/** Customer cancellation */
	public static final String	_17_CUSTOMER_CANCELLATION	= "17";
	/** Customer dispute */
	public static final String	_18_CUSTOMER_DISPUTE	= "18";
	/** Re-enter transaction */
	public static final String	_19_RE_ENTER_TRANSACTION	= "19";
	/** Invalid response */
	public static final String	_20_INVALID_RESPONSE	= "20";
	/** No action taken */
	public static final String	_21_NO_ACTION_TAKEN	= "21";
	/** Suspected malfunction */
	public static final String	_22_SUSPECTED_MALFUNCTION	= "22";
	/** Unacceptable transaction fee */
	public static final String	_23_UNACCEPTABLE_TRANSACTION_FEE	= "23";
	/** File update not supported */
	public static final String	_24_FILE_UPDATE_NOT_SUPPORTED	= "24";
	/** Unable to locate record */
	public static final String	_25_UNABLE_TO_LOCATE_RECORD	= "25";
	/** Duplicate record */
	public static final String	_26_DUPLICATE_RECORD	= "26";
	/** File update field edit error */
	public static final String	_27_FILE_UPDATE_FIELD_EDIT_ERROR	= "27";
	/** File update file locked */
	public static final String	_28_FILE_UPDATE_FILE_LOCKED	= "28";
	/** File update failed */
	public static final String	_29_FILE_UPDATE_FAILED	= "29";
	/** Format error */
	public static final String	_30_FORMAT_ERROR	= "30";
	/** Bank not supported */
	public static final String	_31_BANK_NOT_SUPPORTED	= "31";
	/** Completed partially */
	public static final String	_32_COMPLETED_PARTIALLY	= "32";
	/** Expired card, pick-up */
	public static final String	_33_EXPIRED_CARD_PICK_UP	= "33";
	/** Suspected fraud, pick-up */
	public static final String	_34_SUSPECTED_FRAUD_PICK_UP	= "34";
	/** Contact acquirer, pick-up */
	public static final String	_35_CONTACT_ACQUIRER_PICK_UP	= "35";
	/** Restricted card, pick-up */
	public static final String	_36_RESTRICTED_CARD_PICK_UP	= "36";
	/** Call acquirer security, pick-up */
	public static final String	_37_CALL_ACQUIRER_SECURITY_PICK_UP	= "37";
	/** PIN tries exceeded, pick-up */
	public static final String	_38_PIN_TRIES_EXCEEDED_PICK_UP	= "38";
	/** No credit account */
	public static final String	_39_NO_CREDIT_ACCOUNT	= "39";
	/** Function not supported */
	public static final String	_40_FUNCTION_NOT_SUPPORTED	= "40";
	/** Lost card, pick-up */
	public static final String	_41_LOST_CARD_PICK_UP	= "41";
	/** No universal account */
	public static final String	_42_NO_UNIVERSAL_ACCOUNT	= "42";
	/** Stolen card, pick-up */
	public static final String	_43_STOLEN_CARD_PICK_UP	= "43";
	/** No investment account */
	public static final String	_44_NO_INVESTMENT_ACCOUNT	= "44";
	/** Account closed */
	public static final String	_45_ACCOUNT_CLOSED	= "45";
	/** Identification required */
	public static final String	_46_IDENTIFICATION_REQUIRED	= "46";
	/** Identification cross-check required */
	public static final String	_47_IDENTIFICATION_CROSS_CHECK_REQUIRED	= "47";
	/** No customer record */
	public static final String	_48_NO_CUSTOMER_RECORD	= "48";
	/** Not sufficient funds */
	public static final String	_51_NOT_SUFFICIENT_FUNDS	= "51";
	/** No check account */
	public static final String	_52_NO_CHECK_ACCOUNT	= "52";
	/** No savings account */
	public static final String	_53_NO_SAVINGS_ACCOUNT	= "53";
	/** Expired card */
	public static final String	_54_EXPIRED_CARD	= "54";
	/** Incorrect PIN */
	public static final String	_55_INCORRECT_PIN	= "55";
	/** No card record */
	public static final String	_56_NO_CARD_RECORD	= "56";
	/** Transaction not permitted to cardholder */
	public static final String	_57_TRANSACTION_NOT_PERMITTED_TO_CARDHOLDER	= "57";
	/** Transaction not permitted on terminal */
	public static final String	_58_TRANSACTION_NOT_PERMITTED_ON_TERMINAL	= "58";
	/** Suspected fraud */
	public static final String	_59_SUSPECTED_FRAUD	= "59";
	/** Contact acquirer */
	public static final String	_60_CONTACT_ACQUIRER	= "60";
	/** Exceeds withdrawal limit */
	public static final String	_61_EXCEEDS_WITHDRAWAL_LIMIT	= "61";
	/** Restricted card */
	public static final String	_62_RESTRICTED_CARD	= "62";
	/** Security violation */
	public static final String	_63_SECURITY_VIOLATION	= "63";
	/** Original amount incorrect */
	public static final String	_64_ORIGINAL_AMOUNT_INCORRECT	= "64";
	/** Exceeds withdrawal frequency */
	public static final String	_65_EXCEEDS_WITHDRAWAL_FREQUENCY	= "65";
	/** Call acquirer security */
	public static final String	_66_CALL_ACQUIRER_SECURITY	= "66";
	/** Hard capture */
	public static final String	_67_HARD_CAPTURE	= "67";
	/** Response received too late */
	public static final String	_68_RESPONSE_RECEIVED_TOO_LATE	= "68";
	/** Advice received too late */
	public static final String	_69_ADVICE_RECEIVED_TOO_LATE	= "69";
	/** Dynamic Currency Conversion (DCC) offer */
	public static final String	_70_DCC_OFFER	= "70";
	/** Account not yet activated */
	public static final String	_72_ACCOUNT_NOT_YET_ACTIVATED	= "72";
	/** PIN tries exceeded */
	public static final String	_75_PIN_TRIES_EXCEEDED	= "75";
	/** Intervene, bank approval required */
	public static final String	_77_INTERVENE_BANK_APPROVAL_REQUIRED	= "77";
	/** Intervene, bank approval required for partial amount */
	public static final String	_78_INTERVENE_BANK_APPROVAL_REQUIRED_FOR_PARTIAL_AMOUNT	= "78";
	/** Cut-off in progress */
	public static final String	_90_CUT_OFF_IN_PROGRESS	= "90";
	/** Issuer or switch inoperative */
	public static final String	_91_ISSUER_OR_SWITCH_INOPERATIVE	= "91";
	/** Routing error */
	public static final String	_92_ROUTING_ERROR	= "92";
	/** Violation of law */
	public static final String	_93_VIOLATION_OF_LAW	= "93";
	/** Duplicate transaction */
	public static final String	_94_DUPLICATE_TRANSACTION	= "94";
	/** Reconcile error */
	public static final String	_95_RECONCILE_ERROR	= "95";
	/** System malfunction */
	public static final String	_96_SYSTEM_MALFUNCTION	= "96";
	/** Exceeds cash limit */
	public static final String	_98_EXCEEDS_CASH_LIMIT	= "98";
	/** Transaction not supported by issuer or blocked by issuer */
	public static final String	_5C_NOT_SUPPORTED_OR_BLOCKED_BY_ISSUER	= "5C";
	/** Blocked by cardholder */
	public static final String	_9G_BLOCKED_BY_CARDHOLDER	= "9G";
	/** ATC not incremented */
	public static final String	_A1_ATC_NOT_INCREMENTED	= "A1";
	/** ATC limit exceeded */
	public static final String	_A2_ATC_LIMIT_EXCEEDED	= "A2";
	/** ATC configuration error */
	public static final String	_A3_ATC_CONFIGURATION_ERROR	= "A3";
	/** CVR check failure */
	public static final String	_A4_CVR_CHECK_FAILURE	= "A4";
	/** CVR configuration error */
	public static final String	_A5_CVR_CONFIGURATION_ERROR	= "A5";
	/** TVR check failure */
	public static final String	_A6_TVR_CHECK_FAILURE	= "A6";
	/** TVR configuration error */
	public static final String	_A7_TVR_CONFIGURATION_ERROR	= "A7";
	/** Unacceptable PIN */
	public static final String	_C0_UNACCEPTABLE_PIN	= "C0";
	/** PIN Change failed */
	public static final String	_C1_PIN_CHANGE_FAILED	= "C1";
	/** PIN Unblock failed */
	public static final String	_C2_PIN_UNBLOCK_FAILED	= "C2";
	/** MAC Error */
	public static final String	_D1_MAC_ERROR	= "D1";
	/** Prepay error */
	public static final String	_E1_PREPAY_ERROR	= "E1";
	/** Offline approved (below limits) */
	public static final String	_Y1_OFFLINE_APPROVED	= "Y1";
	/** Unable to go online, approved (network problems) */
	public static final String	_Y3_UNABLE_TO_GO_ONLINE_APPROVED	= "Y3";
	/** Offline declined (below limits) */
	public static final String	_Z1_OFFLINE_DECLINED	= "Z1";
	/** Unable to go online, declined (network problems) */
	public static final String	_Z3_UNABLE_TO_GO_ONLINE_DECLINED	= "Z3";

	private ResponseCode()
	{
	}
}
