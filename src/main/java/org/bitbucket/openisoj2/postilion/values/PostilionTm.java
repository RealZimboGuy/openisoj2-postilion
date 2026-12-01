package org.bitbucket.openisoj2.postilion.values;

/**
 * Keys, and their values, of the nested structured data held under the Postilion:TM key of field 127.22.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class PostilionTm
{
	/** A string of indicators, each of which modifies the meaning of an authorization (01xx). */
	public static final String	KEY_AUTH_IND	= "AuthInd";
	/** XML conforming to the CutoverData schema, marks a reconciliation advice as an on-demand cutover request (0520). */
	public static final String	KEY_CUTOVER_DATA	= "CutoverData";
	/** The transaction type of some related transaction, mandatory in an explicit DCC rate request. */
	public static final String	KEY_REL_TT	= "RelTT";
	/** Indicates that special routing behavior should be applied. */
	public static final String	KEY_ROUTE_IND	= "RouteInd";
	/** The message type received at the source node when it differs from that sent to the sink (0100). */
	public static final String	KEY_SRC_MTI	= "SrcMTI";
	/** The track 2 present indicator (position 1) and track 2 modified indicator (position 2). */
	public static final String	KEY_T2_IND	= "T2Ind";
	/** Marks an advice as a failure or decline notification (0220, 0420). */
	public static final String	KEY_PMT_FAIL_TYPE	= "PmtFailType";
	/** The type of completion if it is not initiated from the original terminal (0220). */
	public static final String	KEY_COMP_IND	= "CompInd";
	/** A string of Strong Customer Authentication exemption and additional SCA flags (0100, 0200). */
	public static final String	KEY_SCA_IND	= "ScaInd";
	/** Whether this transaction was initiated using a foreign card. */
	public static final String	KEY_FOREIGN_CARD	= "ForeignCard";
	/** Indicates that a host response is required for this advice (0220). */
	public static final String	KEY_HOST_RSP_ADV_IND	= "HostRspAdvInd";
	/** AuthInd: the message is to be regarded as a replacement authorization (0120). */
	public static final String	AUTH_IND_R_REPLACEMENT_AUTHORIZATION	= "R";
	/** RouteInd: administrative messages must be routed to the same destination as their linked originals (0600, 0620). */
	public static final String	ROUTE_IND_1_ROUTE_ADMIN_TO_ORIGINAL_DESTINATION	= "1";
	/** RouteInd: the customer indicates that financial messages must be routed using the Application ID from ICC data. */
	public static final String	ROUTE_IND_2_CUSTOMER_ROUTE_BY_APPLICATION_ID	= "2";
	/** RouteInd: the merchant indicates that financial messages must be routed using the Application ID from ICC data. */
	public static final String	ROUTE_IND_3_MERCHANT_ROUTE_BY_APPLICATION_ID	= "3";
	/** PmtFailType: a Failure notification. */
	public static final String	PMT_FAIL_TYPE_1_FAILURE	= "1";
	/** PmtFailType: a Decline notification. */
	public static final String	PMT_FAIL_TYPE_2_DECLINE	= "2";
	/** CompInd: the completion was not initiated from the original terminal (a manual completion). */
	public static final String	COMP_IND_1_MANUAL_COMPLETION	= "1";
	/** ScaInd: Merchant Initiated Transaction (MIT) Exemption. */
	public static final String	SCA_IND_M_MERCHANT_INITIATED	= "M";
	/** ScaInd: Low Value Transaction Exemption. */
	public static final String	SCA_IND_V_LOW_VALUE	= "V";
	/** ScaInd: Low Risk Transaction Exemption. */
	public static final String	SCA_IND_L_LOW_RISK	= "L";
	/** ScaInd: Low Risk Recurring Transaction Exemption. */
	public static final String	SCA_IND_R_LOW_RISK_RECURRING	= "R";
	/** ScaInd: Secure Corporate Payment Transaction Exemption. */
	public static final String	SCA_IND_C_SECURE_CORPORATE_PAYMENT	= "C";
	/** ScaInd: Strong Customer Authentication (SCA) Delegation Exemption. */
	public static final String	SCA_IND_S_SCA_DELEGATION	= "S";
	/** ScaInd: Trusted Beneficiary Exemption. */
	public static final String	SCA_IND_B_TRUSTED_BENEFICIARY	= "B";
	/** ScaInd: Authentication Outage Exemption. */
	public static final String	SCA_IND_O_AUTHENTICATION_OUTAGE	= "O";
	/** ScaInd: PIN Provided for SCA. */
	public static final String	SCA_IND_P_PIN_PROVIDED	= "P";
	/** ScaInd: Single Tap with PIN supported. */
	public static final String	SCA_IND_T_SINGLE_TAP_WITH_PIN	= "T";
	/** ForeignCard: the transaction was initiated using a foreign card. */
	public static final String	FOREIGN_CARD_1_FOREIGN	= "1";
	/** HostRspAdvInd: the advice requires a host response and must not be automatically approved. */
	public static final String	HOST_RSP_ADV_IND_Y_HOST_RESPONSE_REQUIRED	= "Y";
	/** HostRspAdvInd: the advice could not be processed as host response required and was processed as a normal advice. */
	public static final String	HOST_RSP_ADV_IND_X_PROCESSED_AS_NORMAL_ADVICE	= "X";

	private PostilionTm()
	{
	}
}
