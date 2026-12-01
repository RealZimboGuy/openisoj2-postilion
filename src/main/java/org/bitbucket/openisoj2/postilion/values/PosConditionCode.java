package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 25 - POS Condition Code.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class PosConditionCode
{
	/** Normal presentment */
	public static final String	_00_NORMAL_PRESENTMENT	= "00";
	/** Customer not present */
	public static final String	_01_CUSTOMER_NOT_PRESENT	= "01";
	/** Unattended terminal - card can be retained */
	public static final String	_02_UNATTENDED_TERMINAL_CARD_CAN_BE_RETAINED	= "02";
	/** Merchant suspicious */
	public static final String	_03_MERCHANT_SUSPICIOUS	= "03";
	/** Electronic Cash Register interface */
	public static final String	_04_ELECTRONIC_CASH_REGISTER_INTERFACE	= "04";
	/** Customer present, card not present */
	public static final String	_05_CUSTOMER_PRESENT_CARD_NOT_PRESENT	= "05";
	/** Pre-authorized request */
	public static final String	_06_PRE_AUTHORIZED_REQUEST	= "06";
	/** Telephone device required */
	public static final String	_07_TELEPHONE_DEVICE_REQUIRED	= "07";
	/** Mail/telephone order */
	public static final String	_08_MAIL_TELEPHONE_ORDER	= "08";
	/** POS security alert */
	public static final String	_09_POS_SECURITY_ALERT	= "09";
	/** Customer identity verified */
	public static final String	_10_CUSTOMER_IDENTITY_VERIFIED	= "10";
	/** Suspected fraud */
	public static final String	_11_SUSPECTED_FRAUD	= "11";
	/** Security reasons */
	public static final String	_12_SECURITY_REASONS	= "12";
	/** Representation of item */
	public static final String	_13_REPRESENTATION_OF_ITEM	= "13";
	/** Public utility terminal */
	public static final String	_14_PUBLIC_UTILITY_TERMINAL	= "14";
	/** Customer's terminal */
	public static final String	_15_CUSTOMERS_TERMINAL	= "15";
	/** Administrative terminal */
	public static final String	_16_ADMINISTRATIVE_TERMINAL	= "16";
	/** Returned item */
	public static final String	_17_RETURNED_ITEM	= "17";
	/** No check in envelope - return */
	public static final String	_18_NO_CHECK_IN_ENVELOPE_RETURN	= "18";
	/** Deposit out of balance - return */
	public static final String	_19_DEPOSIT_OUT_OF_BALANCE_RETURN	= "19";
	/** Payment out of balance - return */
	public static final String	_20_PAYMENT_OUT_OF_BALANCE_RETURN	= "20";
	/** Manual reversal */
	public static final String	_21_MANUAL_REVERSAL	= "21";
	/** Terminal error - counted */
	public static final String	_22_TERMINAL_ERROR_COUNTED	= "22";
	/** Terminal error - not counted */
	public static final String	_23_TERMINAL_ERROR_NOT_COUNTED	= "23";
	/** Deposit out of balance - apply */
	public static final String	_24_DEPOSIT_OUT_OF_BALANCE_APPLY	= "24";
	/** Payment out of balance - apply */
	public static final String	_25_PAYMENT_OUT_OF_BALANCE_APPLY	= "25";
	/** Withdrawal error - reversed */
	public static final String	_26_WITHDRAWAL_ERROR_REVERSED	= "26";
	/** Unattended terminal - card cannot be retained */
	public static final String	_27_UNATTENDED_TERMINAL_CARD_CANNOT_BE_RETAINED	= "27";
	/** Partial approval allowed */
	public static final String	_41_PARTIAL_APPROVAL_ALLOWED	= "41";

	private PosConditionCode()
	{
	}
}
