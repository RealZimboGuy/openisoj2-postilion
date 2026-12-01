package org.bitbucket.openisoj2.postilion.values;

/**
 * Keys of the nested structured data held under the Postilion:Token:Transaction and Postilion:Token:Card keys of field 127.22.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class TokenData
{
	/** The transaction or card token. */
	public static final String	TOK	= "TOK";
	/** The name of the token set to which the token belongs. */
	public static final String	TSN	= "TSN";
	/** The token set ID, if sent by the Token Server. */
	public static final String	TSI	= "TSI";
	/** The Token Server ID, if sent by the Token Server. */
	public static final String	SID	= "SID";
	/** The Token Expiry Date, if sent by the Token Server. */
	public static final String	TED	= "TED";

	private TokenData()
	{
	}
}
