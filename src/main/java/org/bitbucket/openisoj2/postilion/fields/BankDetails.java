package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.19 - Bank details.
 * <p>
 * The bank details of the payee (recipient) of a payment transaction.
 */
public class BankDetails
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 31;

	private String	bankId;
	private String	branchId;

	public BankDetails()
	{
	}

	public BankDetails(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.bankId = FixedLayout.text(data, 0, 9);
		this.branchId = FixedLayout.text(data, 9, 22);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("bankId", bankId, 9));
		sb.append(FixedLayout.left("branchId", branchId, 22));
		return sb.toString();
	}

	/** The financial institution where the bank account of the recipient is kept. */
	public String getBankId()
	{
		return bankId;
	}

	public void setBankId(String bankId)
	{
		this.bankId = bankId;
	}

	/** The branch where the bank account is kept. */
	public String getBranchId()
	{
		return branchId;
	}

	public void setBranchId(String branchId)
	{
		this.branchId = branchId;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
