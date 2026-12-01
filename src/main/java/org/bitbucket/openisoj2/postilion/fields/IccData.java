package org.bitbucket.openisoj2.postilion.fields;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/**
 * Field 127.25 - Integrated circuit card (ICC) data (ans..9999, LLLLVAR).
 * <p>
 * Data for integrated circuit cards that implement the EMV specification,
 * formatted as an XML object that holds either an IccRequest (0100, 0120,
 * 0200, 0220, 0420) or an IccResponse (0110, 0130, 0210, 0230, 0430, 0610).
 * <p>
 * Subfields are addressed by their element name. An element inside a group
 * is addressed as Group/Element, e.g. IssuerActionCode/Default. Binary EMV
 * values are hex strings.
 */
public class IccData
{
	/** The elements of an IccRequest. */
	public static final class Request
	{
		public static final String	AMOUNT_AUTHORIZED							= "AmountAuthorized";
		public static final String	AMOUNT_OTHER								= "AmountOther";
		public static final String	APPLICATION_IDENTIFIER						= "ApplicationIdentifier";
		public static final String	APPLICATION_INTERCHANGE_PROFILE				= "ApplicationInterchangeProfile";
		public static final String	APPLICATION_TRANSACTION_COUNTER				= "ApplicationTransactionCounter";
		public static final String	APPLICATION_USAGE_CONTROL					= "ApplicationUsageControl";
		public static final String	AUTHORIZATION_RESPONSE_CODE					= "AuthorizationResponseCode";
		public static final String	CARD_AUTHENTICATION_RELIABILITY_INDICATOR	= "CardAuthenticationReliabilityIndicator";
		public static final String	CARD_AUTHENTICATION_RESULTS_CODE			= "CardAuthenticationResultsCode";
		public static final String	CHIP_CONDITION_CODE							= "ChipConditionCode";
		public static final String	CRYPTOGRAM									= "Cryptogram";
		public static final String	CRYPTOGRAM_INFORMATION_DATA					= "CryptogramInformationData";
		public static final String	CUSTOMER_EXCLUSIVE_DATA						= "CustomerExclusiveData";
		public static final String	CVM_LIST									= "CvmList";
		public static final String	CVM_RESULTS									= "CvmResults";
		public static final String	FORM_FACTOR_INDICATOR						= "FormFactorIndicator";
		public static final String	INTERFACE_DEVICE_SERIAL_NUMBER				= "InterfaceDeviceSerialNumber";
		public static final String	ISSUER_ACTION_CODE_DEFAULT					= "IssuerActionCode/Default";
		public static final String	ISSUER_ACTION_CODE_DENIAL					= "IssuerActionCode/Denial";
		public static final String	ISSUER_ACTION_CODE_ONLINE					= "IssuerActionCode/Online";
		public static final String	ISSUER_APPLICATION_DATA						= "IssuerApplicationData";
		public static final String	ISSUER_SCRIPT_RESULTS						= "IssuerScriptResults";
		public static final String	SERVICE_CODE								= "ServiceCode";
		public static final String	TERMINAL_APPLICATION_VERSION_NUMBER			= "TerminalApplicationVersionNumber";
		public static final String	TERMINAL_CAPABILITIES						= "TerminalCapabilities";
		public static final String	TERMINAL_COUNTRY_CODE						= "TerminalCountryCode";
		public static final String	TERMINAL_TYPE								= "TerminalType";
		public static final String	TERMINAL_VERIFICATION_RESULT				= "TerminalVerificationResult";
		public static final String	TRANSACTION_CATEGORY_CODE					= "TransactionCategoryCode";
		public static final String	TRANSACTION_CURRENCY_CODE					= "TransactionCurrencyCode";
		public static final String	TRANSACTION_DATE							= "TransactionDate";
		public static final String	TRANSACTION_SEQUENCE_COUNTER				= "TransactionSequenceCounter";
		public static final String	TRANSACTION_TYPE							= "TransactionType";
		public static final String	UNPREDICTABLE_NUMBER						= "UnpredictableNumber";

		private Request()
		{
		}
	}

	/** The elements of an IccResponse. */
	public static final class Response
	{
		public static final String	APPLICATION_TRANSACTION_COUNTER		= "ApplicationTransactionCounter";
		public static final String	CARD_AUTHENTICATION_RESULTS_CODE	= "CardAuthenticationResultsCode";
		public static final String	ISSUER_AUTHENTICATION_DATA			= "IssuerAuthenticationData";
		public static final String	ISSUER_SCRIPT_TEMPLATE_1			= "IssuerScriptTemplate1";
		public static final String	ISSUER_SCRIPT_TEMPLATE_2			= "IssuerScriptTemplate2";
		public static final String	PRIVATE_RESPONSE_CODE				= "PostilionPrivateIccResponseData/ResponseCode";
		public static final String	PRIVATE_CVR_AUTHENTICATION_RESULTS	= "PostilionPrivateIccResponseData/CVRAuthenticationResults";
		public static final String	PRIVATE_TVR_AUTHENTICATION_RESULTS	= "PostilionPrivateIccResponseData/TVRAuthenticationResults";

		private Response()
		{
		}
	}

	// the order the specification lists the elements in, which is the order
	// they are written in
	private static final List<String>	REQUEST_ORDER	= Arrays.asList(
			Request.AMOUNT_AUTHORIZED, Request.AMOUNT_OTHER,
			Request.APPLICATION_IDENTIFIER,
			Request.APPLICATION_INTERCHANGE_PROFILE,
			Request.APPLICATION_TRANSACTION_COUNTER,
			Request.APPLICATION_USAGE_CONTROL,
			Request.AUTHORIZATION_RESPONSE_CODE,
			Request.CARD_AUTHENTICATION_RELIABILITY_INDICATOR,
			Request.CARD_AUTHENTICATION_RESULTS_CODE,
			Request.CHIP_CONDITION_CODE, Request.CRYPTOGRAM,
			Request.CRYPTOGRAM_INFORMATION_DATA,
			Request.CUSTOMER_EXCLUSIVE_DATA, Request.CVM_LIST,
			Request.CVM_RESULTS, Request.FORM_FACTOR_INDICATOR,
			Request.INTERFACE_DEVICE_SERIAL_NUMBER,
			Request.ISSUER_ACTION_CODE_DEFAULT,
			Request.ISSUER_ACTION_CODE_DENIAL,
			Request.ISSUER_ACTION_CODE_ONLINE,
			Request.ISSUER_APPLICATION_DATA, Request.ISSUER_SCRIPT_RESULTS,
			Request.SERVICE_CODE,
			Request.TERMINAL_APPLICATION_VERSION_NUMBER,
			Request.TERMINAL_CAPABILITIES, Request.TERMINAL_COUNTRY_CODE,
			Request.TERMINAL_TYPE, Request.TERMINAL_VERIFICATION_RESULT,
			Request.TRANSACTION_CATEGORY_CODE,
			Request.TRANSACTION_CURRENCY_CODE, Request.TRANSACTION_DATE,
			Request.TRANSACTION_SEQUENCE_COUNTER, Request.TRANSACTION_TYPE,
			Request.UNPREDICTABLE_NUMBER);

	private static final List<String>	RESPONSE_ORDER	= Arrays.asList(
			Response.APPLICATION_TRANSACTION_COUNTER,
			Response.CARD_AUTHENTICATION_RESULTS_CODE,
			Response.ISSUER_AUTHENTICATION_DATA,
			Response.ISSUER_SCRIPT_TEMPLATE_1,
			Response.ISSUER_SCRIPT_TEMPLATE_2,
			Response.PRIVATE_RESPONSE_CODE,
			Response.PRIVATE_CVR_AUTHENTICATION_RESULTS,
			Response.PRIVATE_TVR_AUTHENTICATION_RESULTS);

	private boolean						response;
	private final Map<String, String>	elements	= new LinkedHashMap<String, String>();

	/** Creates empty ICC data for a request. */
	public IccData()
	{
	}

	public IccData(String xml) throws Exception
	{
		fromMsg(xml);
	}

	public static IccData request()
	{
		return new IccData();
	}

	public static IccData response()
	{
		IccData data = new IccData();
		data.response = true;
		return data;
	}

	public void fromMsg(String xml) throws Exception
	{
		elements.clear();
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setFeature(
				"http://apache.org/xml/features/disallow-doctype-decl", true);
		factory.setExpandEntityReferences(false);
		Element root = factory.newDocumentBuilder()
				.parse(new InputSource(new StringReader(xml)))
				.getDocumentElement();
		if (!"IccData".equals(root.getNodeName()))
			throw new IllegalArgumentException(
					"Not ICC data, the top level element is ["
							+ root.getNodeName() + "]");

		Element body = null;
		for (Element child : children(root))
			if ("IccRequest".equals(child.getNodeName())
					|| "IccResponse".equals(child.getNodeName()))
				body = child;
		if (body == null)
			throw new IllegalArgumentException(
					"ICC data holds neither an IccRequest nor an IccResponse");

		response = "IccResponse".equals(body.getNodeName());
		for (Element element : children(body))
		{
			List<Element> nested = children(element);
			if (nested.isEmpty())
				elements.put(element.getNodeName(), element.getTextContent());
			for (Element inner : nested)
				elements.put(
						element.getNodeName() + "/" + inner.getNodeName(),
						inner.getTextContent());
		}
	}

	private static List<Element> children(Element parent)
	{
		List<Element> result = new ArrayList<Element>();
		NodeList nodes = parent.getChildNodes();
		for (int i = 0; i < nodes.getLength(); i++)
			if (nodes.item(i).getNodeType() == Node.ELEMENT_NODE)
				result.add((Element) nodes.item(i));
		return result;
	}

	public String toMsg()
	{
		List<String> names = new ArrayList<String>();
		for (String name : response ? RESPONSE_ORDER : REQUEST_ORDER)
			if (elements.containsKey(name))
				names.add(name);
		// elements the specification does not list keep the order they were added in
		for (String name : elements.keySet())
			if (!names.contains(name))
				names.add(name);

		String body = response ? "IccResponse" : "IccRequest";
		StringBuilder sb = new StringBuilder();
		sb.append("<IccData><").append(body).append(">");
		String openGroup = null;
		for (String name : names)
		{
			int slash = name.indexOf('/');
			String group = slash < 0 ? null : name.substring(0, slash);
			String element = slash < 0 ? name : name.substring(slash + 1);
			if (openGroup != null && !openGroup.equals(group))
				sb.append("</").append(openGroup).append(">");
			if (group != null && !group.equals(openGroup))
				sb.append("<").append(group).append(">");
			openGroup = group;
			sb.append("<").append(element).append(">")
					.append(escape(elements.get(name))).append("</")
					.append(element).append(">");
		}
		if (openGroup != null)
			sb.append("</").append(openGroup).append(">");
		sb.append("</").append(body).append("></IccData>");
		return sb.toString();
	}

	private static String escape(String value)
	{
		return value.replace("&", "&amp;").replace("<", "&lt;")
				.replace(">", "&gt;");
	}

	/** Whether this holds an IccResponse rather than an IccRequest. */
	public boolean isResponse()
	{
		return response;
	}

	public void setResponse(boolean response)
	{
		this.response = response;
	}

	/**
	 * @param name
	 *            an element name, see {@link Request} and {@link Response}
	 * @return the value of the element, or null if it is not present
	 */
	public String get(String name)
	{
		return elements.get(name);
	}

	public void set(String name, String value)
	{
		if (value == null)
			elements.remove(name);
		else
			elements.put(name, value);
	}

	public boolean isSet(String name)
	{
		return elements.containsKey(name);
	}

	/** The elements that are present, by name. */
	public Map<String, String> getElements()
	{
		return elements;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
