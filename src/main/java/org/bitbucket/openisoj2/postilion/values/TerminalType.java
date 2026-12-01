package org.bitbucket.openisoj2.postilion.values;

/**
 * Terminal type, positions 14 - 15 of field 123 (POS Data Code).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class TerminalType
{
	/** Administrative terminal */
	public static final String	_00_ADMINISTRATIVE_TERMINAL	= "00";
	/** POS terminal */
	public static final String	_01_POS_TERMINAL	= "01";
	/** ATM */
	public static final String	_02_ATM	= "02";
	/** Home terminal */
	public static final String	_03_HOME_TERMINAL	= "03";
	/** Electronic cash register (ECR) */
	public static final String	_04_ELECTRONIC_CASH_REGISTER	= "04";
	/** Dial terminal */
	public static final String	_05_DIAL_TERMINAL	= "05";
	/** Travelers check machine */
	public static final String	_06_TRAVELERS_CHECK_MACHINE	= "06";
	/** Fuel machine */
	public static final String	_07_FUEL_MACHINE	= "07";
	/** Scrip machine */
	public static final String	_08_SCRIP_MACHINE	= "08";
	/** Coupon machine */
	public static final String	_09_COUPON_MACHINE	= "09";
	/** Ticket machine */
	public static final String	_10_TICKET_MACHINE	= "10";
	/** Point-of-banking terminal */
	public static final String	_11_POINT_OF_BANKING_TERMINAL	= "11";
	/** Teller */
	public static final String	_12_TELLER	= "12";
	/** Franchise teller */
	public static final String	_13_FRANCHISE_TELLER	= "13";
	/** Personal banking */
	public static final String	_14_PERSONAL_BANKING	= "14";
	/** Public utility */
	public static final String	_15_PUBLIC_UTILITY	= "15";
	/** Vending */
	public static final String	_16_VENDING	= "16";
	/** Self-service */
	public static final String	_17_SELF_SERVICE	= "17";
	/** Authorization */
	public static final String	_18_AUTHORIZATION	= "18";
	/** Payment */
	public static final String	_19_PAYMENT	= "19";
	/** VRU */
	public static final String	_20_VRU	= "20";
	/** Smart phone */
	public static final String	_21_SMART_PHONE	= "21";
	/** Interactive television */
	public static final String	_22_INTERACTIVE_TELEVISION	= "22";
	/** Personal digital assistant */
	public static final String	_23_PERSONAL_DIGITAL_ASSISTANT	= "23";
	/** Screen phone */
	public static final String	_24_SCREEN_PHONE	= "24";
	/** Business banking */
	public static final String	_25_BUSINESS_BANKING	= "25";
	/** Mobile POS device (mPOS) */
	public static final String	_27_MOBILE_POS_DEVICE	= "27";
	/** Software Point of Sale (SoftPOS) */
	public static final String	_28_SOFTWARE_POINT_OF_SALE	= "28";
	/** E-commerce - Non-secure electronic commerce transaction (No encryption; no authentication) */
	public static final String	_90_E_COMMERCE_NON_SECURE_ELECTRONIC_COMMERCE_TRANSACTION	= "90";
	/** E-commerce - Attempted authentication secure electronic commerce transaction. (Merchant is capable of authenticating the cardholder but was unable to complete the authentication) */
	public static final String	_91_E_COMMERCE_ATTEMPTED_AUTHENTICATION_SECURE_ELECTRONIC_COMMERCE_TRANSACTION	= "91";
	/** E-commerce - Fully authenticated secure electronic commerce transaction with cardholder authentication or authentication value */
	public static final String	_92_E_COMMERCE_FULLY_AUTHENTICATED_SECURE_ELECTRONIC_COMMERCE_TRANSACTION	= "92";
	/** E-commerce - Not recommended for use */
	public static final String	_93_E_COMMERCE_NOT_RECOMMENDED_FOR_USE	= "93";
	/** E-commerce - Not recommended for use */
	public static final String	_94_E_COMMERCE_NOT_RECOMMENDED_FOR_USE	= "94";
	/** E-commerce - Non-authenticated encrypted electronic commerce transaction (using Secure Socket Layer [SSL] / secure channel) with no cardholder authentication or authentication value */
	public static final String	_95_E_COMMERCE_NON_AUTHENTICATED_ENCRYPTED_ELECTRONIC_COMMERCE_TRANSACTION	= "95";
	/** E-commerce - Not recommended for use */
	public static final String	_96_E_COMMERCE_NOT_RECOMMENDED_FOR_USE	= "96";

	private TerminalType()
	{
	}
}
