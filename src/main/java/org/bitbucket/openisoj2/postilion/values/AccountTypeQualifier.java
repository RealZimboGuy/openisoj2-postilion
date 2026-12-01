package org.bitbucket.openisoj2.postilion.values;

/**
 * Account type qualifier, used in field 127.34.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class AccountTypeQualifier
{
	/** Unspecified */
	public static final String	_0_UNSPECIFIED	= "0";
	/** Primary account */
	public static final String	_1_PRIMARY_ACCOUNT	= "1";
	/** Secondary account */
	public static final String	_2_SECONDARY_ACCOUNT	= "2";
	/** Tertiary account */
	public static final String	_3_TERTIARY_ACCOUNT	= "3";

	private AccountTypeQualifier()
	{
	}
}
