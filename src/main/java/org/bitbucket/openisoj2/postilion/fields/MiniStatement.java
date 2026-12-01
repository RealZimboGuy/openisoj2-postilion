package org.bitbucket.openisoj2.postilion.fields;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Field 48 - Additional Data, as used to send mini-statement data downstream.
 * <p>
 * A heading line of tags that identifies the format of the data lines,
 * followed by one or more data lines. The fields of a line are separated by
 * bar characters and each line ends in a tilde, e.g.
 * 
 * <pre>
 * DATE_TIME|SEQ_NR|TRAN_TYPE|TRAN_AMOUNT~19971201123123|001234|01|000000005000~
 * </pre>
 */
public class MiniStatement
{
	/** Sequence number, n6. */
	public static final String	TAG_SEQ_NR		= "SEQ_NR";
	/** Date and time, n14, CCYYMMDDhhmmss. */
	public static final String	TAG_DATE_TIME	= "DATE_TIME";
	/** Terminal ID, n8. */
	public static final String	TAG_TERM_ID		= "TERM_ID";
	/** Transaction type, n2. */
	public static final String	TAG_TRAN_TYPE	= "TRAN_TYPE";
	/** From account type, n2. */
	public static final String	TAG_FROM_ACC	= "FROM_ACC";
	/** To account type, n2. */
	public static final String	TAG_TO_ACC		= "TO_ACC";
	/** Transaction amount, n12. */
	public static final String	TAG_TRAN_AMOUNT	= "TRAN_AMOUNT";
	/** Account ID 1, ans28, left justified, space-filled. */
	public static final String	TAG_ACC_ID1		= "ACC_ID1";
	/** Account ID 2, ans28, left justified, space-filled. */
	public static final String	TAG_ACC_ID2		= "ACC_ID2";
	/** Authorization ID, n6. */
	public static final String	TAG_AUTH_ID		= "AUTH_ID";
	/** Currency code of the transaction amount, n3. */
	public static final String	TAG_CURR_CODE	= "CURR_CODE";
	/** Surcharge, n8. */
	public static final String	TAG_SURCHARGE	= "SURCHARGE";

	private final List<String>				tags	= new ArrayList<String>();
	private final List<Map<String, String>>	lines	= new ArrayList<Map<String, String>>();

	public MiniStatement()
	{
	}

	/**
	 * @param tags
	 *            the tags of the heading line, in order
	 */
	public MiniStatement(String... tags)
	{
		this.tags.addAll(Arrays.asList(tags));
	}

	public static MiniStatement parse(String data)
	{
		MiniStatement statement = new MiniStatement();
		statement.fromMsg(data);
		return statement;
	}

	public void fromMsg(String data)
	{
		tags.clear();
		lines.clear();
		String[] rows = data.split("~", -1);
		// the data ends in a tilde, so the last piece is empty
		int count = rows[rows.length - 1].length() == 0 ? rows.length - 1
				: rows.length;
		if (count == 0)
			return;
		tags.addAll(Arrays.asList(rows[0].split("\\|", -1)));
		for (int i = 1; i < count; i++)
		{
			String[] values = rows[i].split("\\|", -1);
			if (values.length != tags.size())
				throw new IllegalArgumentException("Mini-statement line "
						+ i + " has " + values.length + " fields, the heading has "
						+ tags.size());
			Map<String, String> line = new LinkedHashMap<String, String>();
			for (int j = 0; j < values.length; j++)
				line.put(tags.get(j), values[j]);
			lines.add(line);
		}
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < tags.size(); i++)
			sb.append(i == 0 ? "" : "|").append(tags.get(i));
		sb.append("~");
		for (Map<String, String> line : lines)
		{
			for (int i = 0; i < tags.size(); i++)
			{
				String value = line.get(tags.get(i));
				if (value == null)
					throw new IllegalArgumentException(
							"Mini-statement line has no value for "
									+ tags.get(i));
				if (value.indexOf('|') >= 0 || value.indexOf('~') >= 0)
					throw new IllegalArgumentException(
							"Mini-statement value may not contain | or ~: ["
									+ value + "]");
				sb.append(i == 0 ? "" : "|").append(value);
			}
			sb.append("~");
		}
		return sb.toString();
	}

	/**
	 * Adds a data line.
	 * 
	 * @param values
	 *            one value for each tag of the heading, in the same order
	 */
	public void addLine(String... values)
	{
		if (values.length != tags.size())
			throw new IllegalArgumentException("Expected " + tags.size()
					+ " values, one for each tag");
		Map<String, String> line = new LinkedHashMap<String, String>();
		for (int i = 0; i < values.length; i++)
			line.put(tags.get(i), values[i]);
		lines.add(line);
	}

	/** The tags of the heading line. */
	public List<String> getTags()
	{
		return tags;
	}

	/** The data lines, each a map of tag to value. */
	public List<Map<String, String>> getLines()
	{
		return lines;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
