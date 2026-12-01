package org.bitbucket.openisoj2.postilion.values;

/**
 * Bit flags of the metadata held for each structured data key under the
 * Postilion:MetaData key of field 127.22. The metadata value of a key is the
 * base-10 sum of the flags that apply.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class MetaDataFlag
{
	/** The value should be stored in persistent storage. */
	public static final int	PERSIST						= 1;
	/** The value contains sensitive data. */
	public static final int	SENSITIVE					= 2;
	/** The value should be encrypted before stored in persistent storage. */
	public static final int	STORED_ENCRYPTED			= 4;
	/** The value should be stored in persistent storage until transaction authorization occurs. */
	public static final int	PERSIST_UNTIL_AUTHORIZED	= 8;
	/** The value has been removed from persistent storage after authorization. Never set this in a message. */
	public static final int	REMOVED_AFTER_AUTHORIZATION	= 16;

	private MetaDataFlag()
	{
	}
}
