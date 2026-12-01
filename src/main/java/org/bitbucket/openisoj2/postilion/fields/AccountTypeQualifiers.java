package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.34 - Account Type Qualifiers.
 * <p>
 * Qualifies the account types of field 3, see org.bitbucket.openisoj2.postilion.values.AccountTypeQualifier.
 */
public class AccountTypeQualifiers
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 2;

	private String	fromAccountTypeQualifier;
	private String	toAccountTypeQualifier;

	public AccountTypeQualifiers()
	{
	}

	public AccountTypeQualifiers(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.fromAccountTypeQualifier = FixedLayout.part(data, 0, 1);
		this.toAccountTypeQualifier = FixedLayout.part(data, 1, 1);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("fromAccountTypeQualifier", fromAccountTypeQualifier, 1));
		sb.append(FixedLayout.left("toAccountTypeQualifier", toAccountTypeQualifier, 1));
		return sb.toString();
	}

	/** Qualifies the "From" account type (position 1). */
	public String getFromAccountTypeQualifier()
	{
		return fromAccountTypeQualifier;
	}

	public void setFromAccountTypeQualifier(String fromAccountTypeQualifier)
	{
		this.fromAccountTypeQualifier = fromAccountTypeQualifier;
	}

	/** Qualifies the "To" account type (position 2). */
	public String getToAccountTypeQualifier()
	{
		return toAccountTypeQualifier;
	}

	public void setToAccountTypeQualifier(String toAccountTypeQualifier)
	{
		this.toAccountTypeQualifier = toAccountTypeQualifier;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
