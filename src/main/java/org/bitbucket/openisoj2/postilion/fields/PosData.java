package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.4 - POS Data.
 * <p>
 * Data passed from the Point-of-Service system, e.g. a cash register.
 */
public class PosData
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 22;

	private String	terminalId;
	private String	sequenceNumber;
	private String	operatorId;

	public PosData()
	{
	}

	public PosData(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.terminalId = FixedLayout.text(data, 0, 8);
		this.sequenceNumber = FixedLayout.part(data, 8, 6);
		this.operatorId = FixedLayout.text(data, 14, 8);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("terminalId", terminalId, 8));
		sb.append(FixedLayout.zeroFilled("sequenceNumber", sequenceNumber, 6));
		sb.append(FixedLayout.left("operatorId", operatorId, 8));
		return sb.toString();
	}

	/** The POS terminal ID (positions 1 - 8) identifying the POS terminal on which the transaction was performed. */
	public String getTerminalId()
	{
		return terminalId;
	}

	public void setTerminalId(String terminalId)
	{
		this.terminalId = terminalId;
	}

	/** The POS sequence number (positions 9 - 14). */
	public String getSequenceNumber()
	{
		return sequenceNumber;
	}

	public void setSequenceNumber(String sequenceNumber)
	{
		this.sequenceNumber = sequenceNumber;
	}

	/** The POS operator ID (positions 15 - 22) specifying the cashier that performed the transaction. */
	public String getOperatorId()
	{
		return operatorId;
	}

	public void setOperatorId(String operatorId)
	{
		this.operatorId = operatorId;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
