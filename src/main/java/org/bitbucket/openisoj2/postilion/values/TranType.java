package org.bitbucket.openisoj2.postilion.values;

/**
 * Transaction type, positions 1 - 2 of field 3 (Processing Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class TranType
{
	/** Goods and services */
	public static final String	_00_GOODS_AND_SERVICES	= "00";
	/** Cash withdrawal */
	public static final String	_01_CASH_WITHDRAWAL	= "01";
	/** Debit adjustment */
	public static final String	_02_DEBIT_ADJUSTMENT	= "02";
	/** Check cash/guarantee */
	public static final String	_03_CHECK_CASH_GUARANTEE	= "03";
	/** Check verification */
	public static final String	_04_CHECK_VERIFICATION	= "04";
	/** Eurocheque */
	public static final String	_05_EUROCHEQUE	= "05";
	/** Traveler check */
	public static final String	_06_TRAVELER_CHECK	= "06";
	/** Letter of credit */
	public static final String	_07_LETTER_OF_CREDIT	= "07";
	/** Giro (postal banking) */
	public static final String	_08_GIRO	= "08";
	/** Goods and services with cash back */
	public static final String	_09_GOODS_AND_SERVICES_WITH_CASH_BACK	= "09";
	/** Non-cash e.g. wire transfer */
	public static final String	_10_NON_CASH	= "10";
	/** Fee collection */
	public static final String	_19_FEE_COLLECTION	= "19";
	/** Returns (refund) */
	public static final String	_20_RETURNS	= "20";
	/** Deposit */
	public static final String	_21_DEPOSIT	= "21";
	/** Credit adjustment */
	public static final String	_22_CREDIT_ADJUSTMENT	= "22";
	/** Check deposit guarantee */
	public static final String	_23_CHECK_DEPOSIT_GUARANTEE	= "23";
	/** Check deposit */
	public static final String	_24_CHECK_DEPOSIT	= "24";
	/** General credit (see extended transaction type) */
	public static final String	_25_GENERAL_CREDIT	= "25";
	/** Merchandise dispatch */
	public static final String	_28_MERCHANDISE_DISPATCH	= "28";
	/** Funds disbursement */
	public static final String	_29_FUNDS_DISBURSEMENT	= "29";
	/** Available funds inquiry */
	public static final String	_30_AVAILABLE_FUNDS_INQUIRY	= "30";
	/** Balance inquiry */
	public static final String	_31_BALANCE_INQUIRY	= "31";
	/** General inquiry (see extended transaction type) */
	public static final String	_32_GENERAL_INQUIRY	= "32";
	/** Full-statement inquiry */
	public static final String	_35_FULL_STATEMENT_INQUIRY	= "35";
	/** Merchandise inquiry */
	public static final String	_36_MERCHANDISE_INQUIRY	= "36";
	/** Card verification inquiry */
	public static final String	_37_CARD_VERIFICATION_INQUIRY	= "37";
	/** Mini-statement inquiry */
	public static final String	_38_MINI_STATEMENT_INQUIRY	= "38";
	/** Linked account inquiry */
	public static final String	_39_LINKED_ACCOUNT_INQUIRY	= "39";
	/** Cardholder accounts transfer */
	public static final String	_40_CARDHOLDER_ACCOUNTS_TRANSFER	= "40";
	/** General transfer (see extended transaction type) */
	public static final String	_42_GENERAL_TRANSFER	= "42";
	/** Payment from account */
	public static final String	_50_PAYMENT_FROM_ACCOUNT	= "50";
	/** Payment by deposit */
	public static final String	_51_PAYMENT_BY_DEPOSIT	= "51";
	/** General payment (see extended transaction type) */
	public static final String	_52_GENERAL_PAYMENT	= "52";
	/** Payment to account */
	public static final String	_53_PAYMENT_TO_ACCOUNT	= "53";
	/** Payment from account to account */
	public static final String	_54_PAYMENT_FROM_ACCOUNT_TO_ACCOUNT	= "54";
	/** Place hold on card */
	public static final String	_90_PLACE_HOLD_ON_CARD	= "90";
	/** General admin (see extended transaction type) */
	public static final String	_91_GENERAL_ADMIN	= "91";
	/** Change PIN */
	public static final String	_92_CHANGE_PIN	= "92";
	/** Dead-end general admin (see extended transaction type). */
	public static final String	_93_DEAD_END_GENERAL_ADMIN	= "93";

	private TranType()
	{
	}
}
