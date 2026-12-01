package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 95 - Replacement Amounts.
 * <p>
 * The corrected amounts of a transaction in a partial or full reversal (or the final amounts for the transaction).
 */
public class ReplacementAmounts
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 42;

	private String	actualAmountTransaction;
	private String	actualAmountSettlement;
	private String	actualAmountTransactionFee;
	private String	actualAmountSettlementFee;

	public ReplacementAmounts()
	{
	}

	public ReplacementAmounts(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.actualAmountTransaction = FixedLayout.part(data, 0, 12);
		this.actualAmountSettlement = FixedLayout.part(data, 12, 12);
		this.actualAmountTransactionFee = FixedLayout.part(data, 24, 9);
		this.actualAmountSettlementFee = FixedLayout.part(data, 33, 9);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.zeroFilled("actualAmountTransaction", actualAmountTransaction, 12));
		sb.append(FixedLayout.zeroFilled("actualAmountSettlement", actualAmountSettlement, 12));
		sb.append(FixedLayout.left("actualAmountTransactionFee", actualAmountTransactionFee, 9));
		sb.append(FixedLayout.left("actualAmountSettlementFee", actualAmountSettlementFee, 9));
		return sb.toString();
	}

	/** Actual amount, transaction (positions 1 - 12), in the currency of the transaction. */
	public String getActualAmountTransaction()
	{
		return actualAmountTransaction;
	}

	public void setActualAmountTransaction(String actualAmountTransaction)
	{
		this.actualAmountTransaction = actualAmountTransaction;
	}

	/** Actual amount, settlement (positions 13 - 24), in the settlement currency. */
	public String getActualAmountSettlement()
	{
		return actualAmountSettlement;
	}

	public void setActualAmountSettlement(String actualAmountSettlement)
	{
		this.actualAmountSettlement = actualAmountSettlement;
	}

	/** Actual amount, transaction fee (positions 25 - 33), in format x + n8 where x is C or D. */
	public String getActualAmountTransactionFee()
	{
		return actualAmountTransactionFee;
	}

	public void setActualAmountTransactionFee(String actualAmountTransactionFee)
	{
		this.actualAmountTransactionFee = actualAmountTransactionFee;
	}

	/** Actual amount, settlement fee (positions 34 - 42), in format x + n8 where x is C or D. */
	public String getActualAmountSettlementFee()
	{
		return actualAmountSettlementFee;
	}

	public void setActualAmountSettlementFee(String actualAmountSettlementFee)
	{
		this.actualAmountSettlementFee = actualAmountSettlementFee;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
