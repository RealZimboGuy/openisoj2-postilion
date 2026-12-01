package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 91 - File Update Code.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class FileUpdateCode
{
	/** Add record */
	public static final String	_1_ADD_RECORD	= "1";
	/** Change record */
	public static final String	_2_CHANGE_RECORD	= "2";
	/** Delete record */
	public static final String	_3_DELETE_RECORD	= "3";
	/** Bulk replacement */
	public static final String	_4_BULK_REPLACEMENT	= "4";
	/** Inquiry */
	public static final String	_5_INQUIRY	= "5";
	/** Delete record, system purge */
	public static final String	_6_DELETE_RECORD_SYSTEM_PURGE	= "6";
	/** Add file */
	public static final String	_7_ADD_FILE	= "7";
	/** Delete file */
	public static final String	_8_DELETE_FILE	= "8";

	private FileUpdateCode()
	{
	}
}
