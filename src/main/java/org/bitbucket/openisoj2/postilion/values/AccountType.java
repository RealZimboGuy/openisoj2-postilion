package org.bitbucket.openisoj2.postilion.values;

/**
 * Account type, positions 3 - 4 and 5 - 6 of field 3 (Processing Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class AccountType
{
	/** Default/Unspecified */
	public static final String	_00_DEFAULT_UNSPECIFIED	= "00";
	/** Savings - default */
	public static final String	_10_SAVINGS_DEFAULT	= "10";
	/** Savings – money market */
	public static final String	_11_SAVINGS_MONEY_MARKET	= "11";
	/** Savings – certificate of deposit */
	public static final String	_12_SAVINGS_CERTIFICATE_OF_DEPOSIT	= "12";
	/** Check/Cheque - default */
	public static final String	_20_CHECK_CHEQUE_DEFAULT	= "20";
	/** Check/Cheque – money market */
	public static final String	_21_CHECK_CHEQUE_MONEY_MARKET	= "21";
	/** Credit – default */
	public static final String	_30_CREDIT_DEFAULT	= "30";
	/** Credit – line of credit */
	public static final String	_31_CREDIT_LINE_OF_CREDIT	= "31";
	/** Credit – installment loan */
	public static final String	_32_CREDIT_INSTALLMENT_LOAN	= "32";
	/** Credit – mortgage loan */
	public static final String	_33_CREDIT_MORTGAGE_LOAN	= "33";
	/** Credit – home equity loan */
	public static final String	_34_CREDIT_HOME_EQUITY_LOAN	= "34";
	/** Credit – commercial loan */
	public static final String	_35_CREDIT_COMMERCIAL_LOAN	= "35";
	/** Deferred Debit */
	public static final String	_36_DEFERRED_DEBIT	= "36";
	/** Charge Account */
	public static final String	_38_CHARGE_ACCOUNT	= "38";
	/** Universal – default */
	public static final String	_40_UNIVERSAL_DEFAULT	= "40";
	/** Investment – default */
	public static final String	_50_INVESTMENT_DEFAULT	= "50";
	/** Investment – stock or bond */
	public static final String	_51_INVESTMENT_STOCK_OR_BOND	= "51";
	/** Investment – retirement account */
	public static final String	_52_INVESTMENT_RETIREMENT_ACCOUNT	= "52";
	/** Investment – revolving loan account */
	public static final String	_53_INVESTMENT_REVOLVING_LOAN_ACCOUNT	= "53";
	/** Electronic purse - default */
	public static final String	_60_ELECTRONIC_PURSE_DEFAULT	= "60";
	/** Gift / Stored value card – default */
	public static final String	_70_GIFT_STORED_VALUE_CARD_DEFAULT	= "70";
	/** Gift / Stored value card – single deposit, single use */
	public static final String	_71_GIFT_STORED_VALUE_CARD_SINGLE_DEPOSIT_SINGLE_USE	= "71";
	/** Gift / Stored value card – single deposit, multi-use */
	public static final String	_72_GIFT_STORED_VALUE_CARD_SINGLE_DEPOSIT_MULTI_USE	= "72";
	/** Gift / Stored value card – multi-deposit, multi-use */
	public static final String	_73_GIFT_STORED_VALUE_CARD_MULTI_DEPOSIT_MULTI_USE	= "73";
	/** Prepaid Account */
	public static final String	_90_PREPAID_ACCOUNT	= "90";
	/** Mortgage loan (deprecated, use account type 33) */
	public static final String	_91_MORTGAGE_LOAN	= "91";
	/** Installment loan (deprecated, use account type 32) */
	public static final String	_92_INSTALLMENT_LOAN	= "92";
	/** Employee benefit */
	public static final String	_94_EMPLOYEE_BENEFIT	= "94";
	/** OTC Benefit or PLC (OTC Health Benefit or Private Label Card) */
	public static final String	_95_OTC_BENEFIT_OR_PLC	= "95";
	/** EBT cash benefit */
	public static final String	_96_EBT_CASH_BENEFIT	= "96";
	/** EWIC - electronic women infants and children */
	public static final String	_97_EWIC_ELECTRONIC_WOMEN_INFANTS_AND_CHILDREN	= "97";
	/** EBT food stamp */
	public static final String	_98_EBT_FOOD_STAMP	= "98";

	private AccountType()
	{
	}
}
