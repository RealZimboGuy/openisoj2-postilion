package org.bitbucket.openisoj2.postilion;

/**
 * Field 127.3 - Routing Information (ans48).
 * <p>
 * The totals group, Source Node, Sink Node and systems trace audit numbers
 * associated with a customer transaction.
 */
public class RoutingInformation
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 48;

	private String	sourceNode;
	private String	sinkNode;
	private String	sourceSysTrace;
	private String	sinkSysTrace;
	private String	totalsGroup;

	public RoutingInformation()
	{

	}

	public RoutingInformation(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		if (data == null || data.length() != LENGTH)
			throw new IllegalArgumentException(
					"Routing information must be " + LENGTH
							+ " characters: [" + data + "]");
		this.sourceNode = trimRight(data.substring(0, 12));
		this.sinkNode = trimRight(data.substring(12, 24));
		this.sourceSysTrace = data.substring(24, 30);
		this.sinkSysTrace = data.substring(30, 36);
		this.totalsGroup = trimRight(data.substring(36, 48));
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(left("sourceNode", sourceNode, 12));
		sb.append(left("sinkNode", sinkNode, 12));
		sb.append(zeroFilled("sourceSysTrace", sourceSysTrace, 6));
		sb.append(zeroFilled("sinkSysTrace", sinkSysTrace, 6));
		sb.append(left("totalsGroup", totalsGroup, 12));
		return sb.toString();
	}

	private static String trimRight(String value)
	{
		int end = value.length();
		while (end > 0 && value.charAt(end - 1) == ' ')
			end--;
		return value.substring(0, end);
	}

	private static String left(String name, String value, int length)
	{
		StringBuilder sb = new StringBuilder(check(name, value, length));
		while (sb.length() < length)
			sb.append(' ');
		return sb.toString();
	}

	private static String zeroFilled(String name, String value, int length)
	{
		String checked = check(name, value, length);
		StringBuilder sb = new StringBuilder();
		for (int i = checked.length(); i < length; i++)
			sb.append('0');
		return sb.append(checked).toString();
	}

	private static String check(String name, String value, int length)
	{
		if (value == null)
			return "";
		if (value.length() > length)
			throw new IllegalArgumentException(name + " is longer than "
					+ length + " characters: [" + value + "]");
		return value;
	}

	/** The source node (positions 1 - 12), left justified, space-filled. */
	public String getSourceNode()
	{
		return sourceNode;
	}

	public void setSourceNode(String sourceNode)
	{
		this.sourceNode = sourceNode;
	}

	/** The sink node (positions 13 - 24), left justified, space-filled. */
	public String getSinkNode()
	{
		return sinkNode;
	}

	public void setSinkNode(String sinkNode)
	{
		this.sinkNode = sinkNode;
	}

	/** The source node systems trace audit number (positions 25 - 30). */
	public String getSourceSysTrace()
	{
		return sourceSysTrace;
	}

	public void setSourceSysTrace(String sourceSysTrace)
	{
		this.sourceSysTrace = sourceSysTrace;
	}

	/** The sink node systems trace audit number (positions 31 - 36). */
	public String getSinkSysTrace()
	{
		return sinkSysTrace;
	}

	public void setSinkSysTrace(String sinkSysTrace)
	{
		this.sinkSysTrace = sinkSysTrace;
	}

	/** The totals group (positions 37 - 48), left justified, space-filled. */
	public String getTotalsGroup()
	{
		return totalsGroup;
	}

	public void setTotalsGroup(String totalsGroup)
	{
		this.totalsGroup = totalsGroup;
	}
}
