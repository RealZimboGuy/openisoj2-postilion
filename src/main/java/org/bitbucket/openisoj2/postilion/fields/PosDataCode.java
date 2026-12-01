package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 123 - POS Data Code.
 * <p>
 * Terminal capability, terminal environment and presentation security data. The values of each position are listed in org.bitbucket.openisoj2.postilion.values.
 */
public class PosDataCode
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 15;

	private String	cardDataInputCapability;
	private String	cardholderAuthenticationCapability;
	private String	cardCaptureCapability;
	private String	operatingEnvironment;
	private String	cardholderPresence;
	private String	cardPresence;
	private String	cardDataInputMode;
	private String	cardholderAuthenticationMethod;
	private String	cardholderAuthenticationEntity;
	private String	cardDataOutputCapability;
	private String	terminalOutputCapability;
	private String	pinCaptureCapability;
	private String	terminalOperator;
	private String	terminalType;

	public PosDataCode()
	{
	}

	public PosDataCode(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.cardDataInputCapability = FixedLayout.part(data, 0, 1);
		this.cardholderAuthenticationCapability = FixedLayout.part(data, 1, 1);
		this.cardCaptureCapability = FixedLayout.part(data, 2, 1);
		this.operatingEnvironment = FixedLayout.part(data, 3, 1);
		this.cardholderPresence = FixedLayout.part(data, 4, 1);
		this.cardPresence = FixedLayout.part(data, 5, 1);
		this.cardDataInputMode = FixedLayout.part(data, 6, 1);
		this.cardholderAuthenticationMethod = FixedLayout.part(data, 7, 1);
		this.cardholderAuthenticationEntity = FixedLayout.part(data, 8, 1);
		this.cardDataOutputCapability = FixedLayout.part(data, 9, 1);
		this.terminalOutputCapability = FixedLayout.part(data, 10, 1);
		this.pinCaptureCapability = FixedLayout.part(data, 11, 1);
		this.terminalOperator = FixedLayout.part(data, 12, 1);
		this.terminalType = FixedLayout.part(data, 13, 2);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("cardDataInputCapability", cardDataInputCapability, 1));
		sb.append(FixedLayout.left("cardholderAuthenticationCapability", cardholderAuthenticationCapability, 1));
		sb.append(FixedLayout.left("cardCaptureCapability", cardCaptureCapability, 1));
		sb.append(FixedLayout.left("operatingEnvironment", operatingEnvironment, 1));
		sb.append(FixedLayout.left("cardholderPresence", cardholderPresence, 1));
		sb.append(FixedLayout.left("cardPresence", cardPresence, 1));
		sb.append(FixedLayout.left("cardDataInputMode", cardDataInputMode, 1));
		sb.append(FixedLayout.left("cardholderAuthenticationMethod", cardholderAuthenticationMethod, 1));
		sb.append(FixedLayout.left("cardholderAuthenticationEntity", cardholderAuthenticationEntity, 1));
		sb.append(FixedLayout.left("cardDataOutputCapability", cardDataOutputCapability, 1));
		sb.append(FixedLayout.left("terminalOutputCapability", terminalOutputCapability, 1));
		sb.append(FixedLayout.left("pinCaptureCapability", pinCaptureCapability, 1));
		sb.append(FixedLayout.left("terminalOperator", terminalOperator, 1));
		sb.append(FixedLayout.left("terminalType", terminalType, 2));
		return sb.toString();
	}

	/** The card data input capability of the terminal (position 1). */
	public String getCardDataInputCapability()
	{
		return cardDataInputCapability;
	}

	public void setCardDataInputCapability(String cardDataInputCapability)
	{
		this.cardDataInputCapability = cardDataInputCapability;
	}

	/** The cardholder authentication capability of the terminal (position 2). */
	public String getCardholderAuthenticationCapability()
	{
		return cardholderAuthenticationCapability;
	}

	public void setCardholderAuthenticationCapability(String cardholderAuthenticationCapability)
	{
		this.cardholderAuthenticationCapability = cardholderAuthenticationCapability;
	}

	/** The card capture capability of the terminal (position 3). */
	public String getCardCaptureCapability()
	{
		return cardCaptureCapability;
	}

	public void setCardCaptureCapability(String cardCaptureCapability)
	{
		this.cardCaptureCapability = cardCaptureCapability;
	}

	/** The operating environment of the terminal (position 4). */
	public String getOperatingEnvironment()
	{
		return operatingEnvironment;
	}

	public void setOperatingEnvironment(String operatingEnvironment)
	{
		this.operatingEnvironment = operatingEnvironment;
	}

	/** Whether the cardholder is present (position 5). */
	public String getCardholderPresence()
	{
		return cardholderPresence;
	}

	public void setCardholderPresence(String cardholderPresence)
	{
		this.cardholderPresence = cardholderPresence;
	}

	/** Whether the card is present (position 6). */
	public String getCardPresence()
	{
		return cardPresence;
	}

	public void setCardPresence(String cardPresence)
	{
		this.cardPresence = cardPresence;
	}

	/** The actual card data input mode of the transaction (position 7). */
	public String getCardDataInputMode()
	{
		return cardDataInputMode;
	}

	public void setCardDataInputMode(String cardDataInputMode)
	{
		this.cardDataInputMode = cardDataInputMode;
	}

	/** The actual cardholder authentication method of the transaction (position 8). */
	public String getCardholderAuthenticationMethod()
	{
		return cardholderAuthenticationMethod;
	}

	public void setCardholderAuthenticationMethod(String cardholderAuthenticationMethod)
	{
		this.cardholderAuthenticationMethod = cardholderAuthenticationMethod;
	}

	/** The cardholder authentication entity of the transaction (position 9). */
	public String getCardholderAuthenticationEntity()
	{
		return cardholderAuthenticationEntity;
	}

	public void setCardholderAuthenticationEntity(String cardholderAuthenticationEntity)
	{
		this.cardholderAuthenticationEntity = cardholderAuthenticationEntity;
	}

	/** The card data output capability of the terminal (position 10). */
	public String getCardDataOutputCapability()
	{
		return cardDataOutputCapability;
	}

	public void setCardDataOutputCapability(String cardDataOutputCapability)
	{
		this.cardDataOutputCapability = cardDataOutputCapability;
	}

	/** The terminal output capability of the terminal (position 11). */
	public String getTerminalOutputCapability()
	{
		return terminalOutputCapability;
	}

	public void setTerminalOutputCapability(String terminalOutputCapability)
	{
		this.terminalOutputCapability = terminalOutputCapability;
	}

	/** The PIN capture capability of the terminal (position 12). */
	public String getPinCaptureCapability()
	{
		return pinCaptureCapability;
	}

	public void setPinCaptureCapability(String pinCaptureCapability)
	{
		this.pinCaptureCapability = pinCaptureCapability;
	}

	/** The terminal operator (position 13). */
	public String getTerminalOperator()
	{
		return terminalOperator;
	}

	public void setTerminalOperator(String terminalOperator)
	{
		this.terminalOperator = terminalOperator;
	}

	/** The terminal type (positions 14 and 15). */
	public String getTerminalType()
	{
		return terminalType;
	}

	public void setTerminalType(String terminalType)
	{
		this.terminalType = terminalType;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
