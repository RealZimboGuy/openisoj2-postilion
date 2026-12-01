package org.bitbucket.openisoj2.postilion.values;

/**
 * Track 2 present indicator, position 1 of the T2Ind key of Postilion:TM.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class Track2PresentIndicator
{
	/** Track 2 data was absent in the original message received at the source node */
	public static final String	_0_TRACK_2_DATA_WAS_ABSENT_IN_THE_ORIGINAL	= "0";
	/** Track 2 data was present in the original message received at the source node */
	public static final String	_1_TRACK_2_DATA_WAS_PRESENT_IN_THE_ORIGINAL	= "1";

	private Track2PresentIndicator()
	{
	}
}
