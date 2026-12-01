package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.48 - Dynamic Currency Conversion Status Code.
 * <p>
 * Details related to Dynamic Currency Conversion (DCC) processing. Each position is Y, N or U (not set).
 */
public class DccStatusCode
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 3;

	private String	dccAllowed;
	private String	dccAvailable;
	private String	dccAccepted;

	public DccStatusCode()
	{
	}

	public DccStatusCode(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.dccAllowed = FixedLayout.part(data, 0, 1);
		this.dccAvailable = FixedLayout.part(data, 1, 1);
		this.dccAccepted = FixedLayout.part(data, 2, 1);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("dccAllowed", dccAllowed, 1));
		sb.append(FixedLayout.left("dccAvailable", dccAvailable, 1));
		sb.append(FixedLayout.left("dccAccepted", dccAccepted, 1));
		return sb.toString();
	}

	/** Whether or not DCC is allowed for the transaction (position 1). */
	public String getDccAllowed()
	{
		return dccAllowed;
	}

	public void setDccAllowed(String dccAllowed)
	{
		this.dccAllowed = dccAllowed;
	}

	/** Whether or not a DCC offer has been retrieved successfully (position 2). */
	public String getDccAvailable()
	{
		return dccAvailable;
	}

	public void setDccAvailable(String dccAvailable)
	{
		this.dccAvailable = dccAvailable;
	}

	/** Whether or not the DCC offer has been accepted (position 3). */
	public String getDccAccepted()
	{
		return dccAccepted;
	}

	public void setDccAccepted(String dccAccepted)
	{
		this.dccAccepted = dccAccepted;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
