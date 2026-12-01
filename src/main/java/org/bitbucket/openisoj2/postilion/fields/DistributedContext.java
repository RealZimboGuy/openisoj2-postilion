package org.bitbucket.openisoj2.postilion.fields;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Field 127.60 - Distributed Context (ans..999).
 * <p>
 * A JSON value holding the Trace ID, a unique identifier of a message that
 * can be used to identify related spans in a message flow:
 * 
 * <pre>
 * {"DistributedTraceContext":{"traceId":"..."}}
 * </pre>
 */
public class DistributedContext
{
	private static final Pattern	TRACE_ID	= Pattern
			.compile("\"DistributedTraceContext\"\\s*:\\s*\\{\\s*\"traceId\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"\\s*\\}");

	private String					traceId;

	public DistributedContext()
	{
	}

	public DistributedContext(String json)
	{
		fromMsg(json);
	}

	public static DistributedContext ofTraceId(String traceId)
	{
		DistributedContext context = new DistributedContext();
		context.setTraceId(traceId);
		return context;
	}

	public void fromMsg(String json)
	{
		Matcher matcher = TRACE_ID.matcher(json == null ? "" : json);
		if (!matcher.find())
			throw new IllegalArgumentException(
					"Not a distributed trace context: [" + json + "]");
		this.traceId = unescape(matcher.group(1));
	}

	public String toMsg()
	{
		if (traceId == null)
			throw new IllegalArgumentException("The trace ID is required");
		return "{\"DistributedTraceContext\":{\"traceId\":\"" + escape(traceId)
				+ "\"}}";
	}

	private static String escape(String value)
	{
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < value.length(); i++)
		{
			char c = value.charAt(i);
			if (c == '"' || c == '\\')
				sb.append('\\').append(c);
			else if (c < 0x20)
				sb.append(String.format("\\u%04x", (int) c));
			else
				sb.append(c);
		}
		return sb.toString();
	}

	private static String unescape(String value)
	{
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < value.length(); i++)
		{
			char c = value.charAt(i);
			if (c != '\\' || i + 1 >= value.length())
			{
				sb.append(c);
				continue;
			}
			char next = value.charAt(++i);
			if (next == 'u' && i + 4 < value.length())
			{
				sb.append((char) Integer.parseInt(
						value.substring(i + 1, i + 5), 16));
				i += 4;
			}
			else if (next == 'n')
				sb.append('\n');
			else if (next == 't')
				sb.append('\t');
			else if (next == 'r')
				sb.append('\r');
			else
				sb.append(next);
		}
		return sb.toString();
	}

	public String getTraceId()
	{
		return traceId;
	}

	public void setTraceId(String traceId)
	{
		this.traceId = traceId;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
