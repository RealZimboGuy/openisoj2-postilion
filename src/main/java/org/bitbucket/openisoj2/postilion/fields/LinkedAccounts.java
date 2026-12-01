package org.bitbucket.openisoj2.postilion.fields;

import java.util.ArrayList;
import java.util.List;

/**
 * Field 48 - Additional Data, as used in the response to a linked account
 * inquiry.
 * <p>
 * Holds the accounts linked to the card that initiated the transaction, 46
 * characters an account, for up to 20 accounts.
 */
public class LinkedAccounts
{
	public static final int	ACCOUNT_LENGTH	= 46;
	public static final int	MAX_ACCOUNTS	= 20;

	/** An account linked to the card. */
	public static class Account
	{
		private String	accountId;
		private String	accountType;
		private String	currencyCode;
		private String	ledgerBalance;

		public Account()
		{
		}

		public Account(String accountId, String accountType,
				String currencyCode, String ledgerBalance)
		{
			this.accountId = accountId;
			this.accountType = accountType;
			this.currencyCode = currencyCode;
			this.ledgerBalance = ledgerBalance;
		}

		/** The identifier uniquely identifying the account (28, left justified, space-filled). */
		public String getAccountId()
		{
			return accountId;
		}

		public void setAccountId(String accountId)
		{
			this.accountId = accountId;
		}

		/** The ISO 8583 account type of the account (2). */
		public String getAccountType()
		{
			return accountType;
		}

		public void setAccountType(String accountType)
		{
			this.accountType = accountType;
		}

		/** The ISO numeric currency code of the account (3). */
		public String getCurrencyCode()
		{
			return currencyCode;
		}

		public void setCurrencyCode(String currencyCode)
		{
			this.currencyCode = currencyCode;
		}

		/**
		 * The ledger balance of the account (13). The first character is the
		 * sign, D for a debit (negative) balance and C for a credit
		 * (positive) balance, followed by 12 digits.
		 */
		public String getLedgerBalance()
		{
			return ledgerBalance;
		}

		public void setLedgerBalance(String ledgerBalance)
		{
			this.ledgerBalance = ledgerBalance;
		}
	}

	private final List<Account>	accounts	= new ArrayList<Account>();

	public LinkedAccounts()
	{
	}

	public LinkedAccounts(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		accounts.clear();
		if (data.length() % ACCOUNT_LENGTH != 0)
			throw new IllegalArgumentException(
					"Linked account data must be a multiple of "
							+ ACCOUNT_LENGTH + " characters, not "
							+ data.length());
		for (int start = 0; start < data.length(); start += ACCOUNT_LENGTH)
			accounts.add(new Account(FixedLayout.text(data, start, 28),
					FixedLayout.part(data, start + 28, 2), FixedLayout.part(
							data, start + 30, 3), FixedLayout.part(data,
							start + 33, 13)));
	}

	public String toMsg()
	{
		if (accounts.size() > MAX_ACCOUNTS)
			throw new IllegalArgumentException("At most " + MAX_ACCOUNTS
					+ " linked accounts can be returned");
		StringBuilder sb = new StringBuilder();
		for (Account account : accounts)
		{
			sb.append(FixedLayout.left("accountId", account.accountId, 28));
			sb.append(FixedLayout.left("accountType", account.accountType, 2));
			sb.append(FixedLayout.left("currencyCode", account.currencyCode, 3));
			sb.append(FixedLayout.left("ledgerBalance", account.ledgerBalance,
					13));
		}
		return sb.toString();
	}

	public List<Account> getAccounts()
	{
		return accounts;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
