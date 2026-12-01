package org.bitbucket.openisoj2.postilion.values;

/**
 * Amount type, used in field 54 (Additional Amounts).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class AmountType
{
	/** Ledger balance */
	public static final String	_01_LEDGER_BALANCE	= "01";
	/** Available balance */
	public static final String	_02_AVAILABLE_BALANCE	= "02";
	/** Amount owing */
	public static final String	_03_AMOUNT_OWING	= "03";
	/** Amount due */
	public static final String	_04_AMOUNT_DUE	= "04";
	/** Remaining this cycle */
	public static final String	_20_REMAINING_THIS_CYCLE	= "20";
	/** Cash */
	public static final String	_40_CASH	= "40";
	/** Amount goods and services */
	public static final String	_41_AMOUNT_GOODS_AND_SERVICES	= "41";
	/** Approved */
	public static final String	_53_APPROVED	= "53";
	/** Tip */
	public static final String	_56_TIP	= "56";
	/** Available credit */
	public static final String	_90_AVAILABLE_CREDIT	= "90";
	/** Credit limit */
	public static final String	_91_CREDIT_LIMIT	= "91";

	private AmountType()
	{
	}
}
