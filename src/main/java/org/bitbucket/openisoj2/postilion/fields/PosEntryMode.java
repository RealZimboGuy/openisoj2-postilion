package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 22 - POS Entry Mode.
 * <p>
 * How the account number and expiry date were captured, and the PIN capture capability of the terminal.
 */
public class PosEntryMode
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 3;

	private String	panEntryMode;
	private String	pinEntryCapability;

	public PosEntryMode()
	{
	}

	public PosEntryMode(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.panEntryMode = FixedLayout.part(data, 0, 2);
		this.pinEntryCapability = FixedLayout.part(data, 2, 1);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("panEntryMode", panEntryMode, 2));
		sb.append(FixedLayout.left("pinEntryCapability", pinEntryCapability, 1));
		return sb.toString();
	}

	/** PAN entry mode (positions 1 - 2), see org.bitbucket.openisoj2.postilion.values.PanEntryMode. */
	public String getPanEntryMode()
	{
		return panEntryMode;
	}

	public void setPanEntryMode(String panEntryMode)
	{
		this.panEntryMode = panEntryMode;
	}

	/** PIN entry capability (position 3), see org.bitbucket.openisoj2.postilion.values.PinEntryCapability. */
	public String getPinEntryCapability()
	{
		return pinEntryCapability;
	}

	public void setPinEntryCapability(String pinEntryCapability)
	{
		this.pinEntryCapability = pinEntryCapability;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
