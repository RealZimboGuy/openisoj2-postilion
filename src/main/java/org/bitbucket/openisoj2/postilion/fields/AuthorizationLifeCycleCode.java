package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 57 - Authorization Life-cycle Code.
 * <p>
 * The time period for which the acquirer is requesting guarantee of funds.
 */
public class AuthorizationLifeCycleCode
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 3;

	private String	timeCode;
	private String	timeInterval;

	public AuthorizationLifeCycleCode()
	{
	}

	public AuthorizationLifeCycleCode(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.timeCode = FixedLayout.part(data, 0, 1);
		this.timeInterval = FixedLayout.part(data, 1, 2);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("timeCode", timeCode, 1));
		sb.append(FixedLayout.zeroFilled("timeInterval", timeInterval, 2));
		return sb.toString();
	}

	/** Time code (position 1): 1 calendar days, 2 hours, 3 minutes. */
	public String getTimeCode()
	{
		return timeCode;
	}

	public void setTimeCode(String timeCode)
	{
		this.timeCode = timeCode;
	}

	/** Time interval (positions 2 - 3), 01 through 99. */
	public String getTimeInterval()
	{
		return timeInterval;
	}

	public void setTimeInterval(String timeInterval)
	{
		this.timeInterval = timeInterval;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
