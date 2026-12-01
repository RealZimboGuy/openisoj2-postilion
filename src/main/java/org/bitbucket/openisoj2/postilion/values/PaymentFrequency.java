package org.bitbucket.openisoj2.postilion.values;

/**
 * Frequency of a scheduled payment or transfer.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class PaymentFrequency
{
	/** Weekly */
	public static final String	_00_WEEKLY	= "00";
	/** Biweekly */
	public static final String	_01_BIWEEKLY	= "01";
	/** Twicemonthly */
	public static final String	_02_TWICEMONTHLY	= "02";
	/** Monthly */
	public static final String	_03_MONTHLY	= "03";
	/** Fourweeks */
	public static final String	_04_FOURWEEKS	= "04";
	/** Bimonthly */
	public static final String	_05_BIMONTHLY	= "05";
	/** Quarterly */
	public static final String	_06_QUARTERLY	= "06";
	/** Semiannually */
	public static final String	_07_SEMIANNUALLY	= "07";
	/** Annualy */
	public static final String	_08_ANNUALY	= "08";

	private PaymentFrequency()
	{
	}
}
