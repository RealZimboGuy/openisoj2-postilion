package org.bitbucket.openisoj2.postilion.fields;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.bitbucket.openisoj2.postilion.structdata.StructuredData;

/**
 * Field 127.40 - Transaction Reference (ans..512).
 * <p>
 * A list of transaction references that can be used to match linked
 * transactions in addition to the switch key. The field is packed in the same
 * key/value layout as structured data, with the keys M0 - M11 for matching
 * references, O0 - O11 for original references and PrioritizeOriginalRefs.
 */
public class TransactionReference
{
	/** Matching and original references together may not exceed this number. */
	public static final int		MAX_REFERENCES			= 12;
	public static final int		MAX_REFERENCE_LENGTH	= 32;

	public static final String	KEY_PRIORITIZE_ORIGINAL_REFS	= "PrioritizeOriginalRefs";

	private final List<String>	matchingReferences		= new ArrayList<String>();
	private final List<String>	originalReferences		= new ArrayList<String>();
	private boolean				prioritizeOriginalRefs;

	public TransactionReference()
	{
	}

	public TransactionReference(String data) throws Exception
	{
		fromMsg(data);
	}

	public void fromMsg(String data) throws Exception
	{
		matchingReferences.clear();
		originalReferences.clear();
		prioritizeOriginalRefs = false;

		StructuredData pairs = new StructuredData();
		pairs.unpack(data);
		String[] matching = new String[MAX_REFERENCES];
		String[] original = new String[MAX_REFERENCES];
		for (Map.Entry<String, String> entry : pairs.entrySet())
		{
			String key = entry.getKey();
			if (KEY_PRIORITIZE_ORIGINAL_REFS.equals(key))
			{
				prioritizeOriginalRefs = "1".equals(entry.getValue());
				continue;
			}
			int index = index(key);
			if (index < 0)
				throw new IllegalArgumentException(
						"Unknown transaction reference key [" + key + "]");
			if (key.charAt(0) == 'M')
				matching[index] = entry.getValue();
			else
				original[index] = entry.getValue();
		}
		for (int i = 0; i < MAX_REFERENCES; i++)
		{
			if (matching[i] != null)
				matchingReferences.add(matching[i]);
			if (original[i] != null)
				originalReferences.add(original[i]);
		}
	}

	private static int index(String key)
	{
		if (key.length() < 2 || (key.charAt(0) != 'M' && key.charAt(0) != 'O'))
			return -1;
		try
		{
			int index = Integer.parseInt(key.substring(1));
			return index >= 0 && index < MAX_REFERENCES ? index : -1;
		}
		catch (NumberFormatException ex)
		{
			return -1;
		}
	}

	public String toMsg() throws Exception
	{
		if (matchingReferences.size() + originalReferences.size() > MAX_REFERENCES)
			throw new IllegalArgumentException(
					"The total number of matching and original references may not exceed "
							+ MAX_REFERENCES);
		StructuredData pairs = new StructuredData();
		for (int i = 0; i < matchingReferences.size(); i++)
			pairs.put("M" + i, check(matchingReferences.get(i)));
		for (int i = 0; i < originalReferences.size(); i++)
			pairs.put("O" + i, check(originalReferences.get(i)));
		if (prioritizeOriginalRefs)
			pairs.put(KEY_PRIORITIZE_ORIGINAL_REFS, "1");
		return pairs.toMsg();
	}

	private static String check(String reference)
	{
		if (reference == null || reference.length() == 0
				|| reference.length() > MAX_REFERENCE_LENGTH)
			throw new IllegalArgumentException(
					"A transaction reference must be 1 to "
							+ MAX_REFERENCE_LENGTH + " characters: ["
							+ reference + "]");
		if (reference.indexOf(',') >= 0)
			throw new IllegalArgumentException(
					"A transaction reference must not contain a comma: ["
							+ reference + "]");
		return reference;
	}

	/**
	 * Matching references (M0 - M11) stored for this transaction, which linked
	 * transactions can use to indicate this transaction as their original.
	 */
	public List<String> getMatchingReferences()
	{
		return matchingReferences;
	}

	/**
	 * Original references (O0 - O11) used to link this transaction to an
	 * original.
	 */
	public List<String> getOriginalReferences()
	{
		return originalReferences;
	}

	/**
	 * Whether the original references are a prioritized list, in which a
	 * reference with a smaller index has a higher priority.
	 */
	public boolean isPrioritizeOriginalRefs()
	{
		return prioritizeOriginalRefs;
	}

	public void setPrioritizeOriginalRefs(boolean prioritizeOriginalRefs)
	{
		this.prioritizeOriginalRefs = prioritizeOriginalRefs;
	}
}
