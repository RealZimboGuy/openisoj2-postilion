package org.bitbucket.openisoj2.postilion.values;

/**
 * UCAF collection indicator, the first subfield of field 127.32 (UCAF Data).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class UcafCollectionIndicator
{
	/** No Authentication: UCAF data collection is not supported at the merchant. */
	public static final String	_0_NO_AUTHENTICATION	= "0";
	/** Attempted Authentication: UCAF data collection is supported by the merchant, but was unable to complete the authentication. */
	public static final String	_1_ATTEMPTED_AUTHENTICATION	= "1";
	/** Full Authentication: UCAF data collection is supported by the merchant and the UCAF data was populated. */
	public static final String	_2_FULL_AUTHENTICATION	= "2";
	/** Static Authentication: UCAF data is present as the Mastercard assigned Static Accountholder Authentication Value (AAV). */
	public static final String	_3_STATIC_AUTHENTICATION	= "3";
	/** Insights Authentication: UCAF data is present as the Insights AAV for Mastercard Identity Check. */
	public static final String	_4_INSIGHTS_AUTHENTICATION	= "4";
	/** Issuer Risk Based Decisioning. */
	public static final String	_5_ISSUER_RISK_BASED_DECISIONING	= "5";
	/** Merchant Risk Based Decisioning. */
	public static final String	_6_MERCHANT_RISK_BASED_DECISIONING	= "6";
	/** Partial shipment or recurring payment (Liability will depend on the original UCAF values provided). */
	public static final String	_7_PARTIAL_SHIPMENT_OR_RECURRING_PAYMENT	= "7";

	private UcafCollectionIndicator()
	{
	}
}
