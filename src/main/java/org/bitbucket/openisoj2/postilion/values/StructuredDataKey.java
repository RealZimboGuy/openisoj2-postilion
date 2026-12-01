package org.bitbucket.openisoj2.postilion.values;

/**
 * Keys defined for field 127.22 (Structured data).
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class StructuredDataKey
{
	/** The domain of the user currently logged in to the PostCard User Interfaces (0320, 0322). */
	public static final String	USER_DOMAIN	= "Postilion:UserDomain";
	/** The ID of the user currently logged in to the PostCard User Interfaces (0320, 0322). */
	public static final String	USER_ID	= "Postilion:UserID";
	/** A free-form customer transaction description of up to 100 characters. */
	public static final String	TRANSACTION_DESCRIPTION	= "Postilion:TransactionDescription";
	/** Present if a reversal advice is a timeout reversal and the sink node reverses late online responses (0420). */
	public static final String	TM_TIMEOUT_REV	= "Postilion:TMTimeoutRev";
	/** The field 39 value that was received in a late online response (0420). */
	public static final String	LATE_RSP_CODE	= "Postilion:LateRspCode";
	/** The field 15 value that was sent upstream in the original online request that timed out (0420). */
	public static final String	ORIG_TRAN_SINK_NODE_DATE_SETTLEMENT	= "Postilion:OrigTranSinkNodeDateSettlement";
	/** Contains 'I' in messages that form part of an incremental authorization chain. */
	public static final String	INC_AUTH	= "IncAuth";
	/** Nested structured data used by Transaction Manager, see PostilionTm for its keys. */
	public static final String	TM	= "Postilion:TM";
	/** Nested structured data holding single-use transaction token information, see TokenData for its keys. */
	public static final String	TOKEN_TRANSACTION	= "Postilion:Token:Transaction";
	/** Nested structured data holding multi-use card token information, see TokenData for its keys. */
	public static final String	TOKEN_CARD	= "Postilion:Token:Card";
	/** The Realtime Account Updater (RAU) XML structure holding replacement payment card details. */
	public static final String	REALTIME_ACCOUNT_UPDATER	= "RealtimeAccountUpdater";
	/** The remote batch number as determined by the source entity. */
	public static final String	REMOTE_BATCH_NR	= "RemoteBatchNr";
	/** The Card Brand Name of the Card Product that was matched during routing. */
	public static final String	CARD_TYPE	= "CARD_TYPE";
	/** 1 when the transaction requested a network tokenization cryptogram, 2 for linked completions or incremental authorizations. */
	public static final String	CREATE_NETWORK_TRAN_TOKEN	= "CreateNetworkTranToken";
	/** Set when updating a recurring network transaction token. */
	public static final String	UPDATE_NETWORK_TRAN_TOKEN	= "UpdateNetworkTranToken";
	/** The network token. */
	public static final String	TOKEN_NETWORK	= "Postilion:Token:Network";
	/** The network transaction token (0100, 0200). */
	public static final String	TOKEN_NETWORK_TRAN_TOKEN_ID	= "Postilion:Token:NetworkTran:TokenID";
	/** The network transaction token expiry date (0100, 0200). */
	public static final String	TOKEN_NETWORK_TRAN_TOKEN_EXPIRY_DATE	= "Postilion:Token:NetworkTran:TokenExpiryDate";
	/** The network transaction token DPAN. Sensitive, must not be logged in the clear. */
	public static final String	TOKEN_NETWORK_TRAN_DPAN	= "Postilion:Token:NetworkTran:DPan";
	/** The network transaction token DPAN expiry date. */
	public static final String	TOKEN_NETWORK_TRAN_DPAN_EXP	= "Postilion:Token:NetworkTran:DPanExp";
	/** The network transaction token cryptogram (0100, 0200). */
	public static final String	TOKEN_NETWORK_TRAN_TOKEN_CRYPTOGRAM	= "Postilion:Token:NetworkTran:TokenCryptogram";
	/** Whether field 2 and field 14 of a network token transaction have been automatically replaced. */
	public static final String	NETWORK_TOKEN_CARD_DETAILS_IND	= "NetworkTokenCardDetailsInd";
	/** When Transaction Manager first received the transaction, as yyyy-mm-dd hh:mm:ss.fff. */
	public static final String	TRANSACTION_ARRIVAL_TIMESTAMP	= "Postilion:TransactionArrivalTimestamp";
	/** Nested structured data holding the metadata bit flags of every other key, see MetaDataFlag. */
	public static final String	META_DATA	= "Postilion:MetaData";
	/** XML that conforms to the AdditionalAmountData XSD. */
	public static final String	XML_ADDITIONAL_AMOUNT_DATA	= "Postilion:AdditionalAmountData";
	/** XML that conforms to the AirlineItineraryData XSD. */
	public static final String	XML_AIRLINE_ITINERARY_DATA	= "Postilion:AirlineItineraryData";
	/** XML that conforms to the CardManagementBalancesAdjustmentLoad XSD. */
	public static final String	XML_CARD_MANAGEMENT_BALANCES_ADJUSTMENT_LOAD	= "Postilion:CardManagementBalancesAdjustmentLoad";
	/** XML that conforms to the CardManagementUpdateData XSD. */
	public static final String	XML_CARD_MANAGEMENT_UPDATE_DATA	= "Postilion:CardManagementUpdateData";
	/** XML that conforms to the CardManagementUpdateLoad XSD. */
	public static final String	XML_CARD_MANAGEMENT_UPDATE_LOAD	= "Postilion:CardManagementUpdateLoad";
	/** XML that conforms to the CheckData XSD. */
	public static final String	XML_CHECK_DATA	= "Postilion:CheckData";
	/** XML that conforms to the CurrencyConvInfo XSD. */
	public static final String	XML_CURRENCY_CONV_INFO	= "Postilion:CurrencyConvInfo";
	/** XML that conforms to the ElectronicBenefitTransfer XSD. */
	public static final String	XML_ELECTRONIC_BENEFIT_TRANSFER	= "Postilion:ElectronicBenefitTransfer";
	/** XML that conforms to the ExtendedPosData XSD. */
	public static final String	XML_EXTENDED_POS_DATA	= "Postilion:ExtendedPosData";
	/** XML that conforms to the FailedDCCOfferMetaData XSD. */
	public static final String	XML_FAILED_DCC_OFFER_META_DATA	= "Postilion:FailedDCCOfferMetaData";
	/** XML that conforms to the FleetCardData XSD. */
	public static final String	XML_FLEET_CARD_DATA	= "Postilion:FleetCardData";
	/** XML that conforms to the FleetData XSD. */
	public static final String	XML_FLEET_DATA	= "Postilion:FleetData";
	/** XML that conforms to the FleetDataRsp XSD. */
	public static final String	XML_FLEET_DATA_RSP	= "Postilion:FleetDataRsp";
	/** XML that conforms to the LodgingData XSD. */
	public static final String	XML_LODGING_DATA	= "Postilion:LodgingData";
	/** XML that conforms to the PrepaidMerchandise XSD. */
	public static final String	XML_PREPAID_MERCHANDISE	= "Postilion:PrepaidMerchandise";
	/** XML that conforms to the PurchasingCardData XSD. */
	public static final String	XML_PURCHASING_CARD_DATA	= "Postilion:PurchasingCardData";
	/** XML that conforms to the RealtimeSubstantiation XSD. */
	public static final String	XML_REALTIME_SUBSTANTIATION	= "Postilion:RealtimeSubstantiation";
	/** XML that conforms to the StatementData XSD. */
	public static final String	XML_STATEMENT_DATA	= "Postilion:StatementData";
	/** XML that conforms to the TrnRiskAnalysis XSD. */
	public static final String	XML_TRN_RISK_ANALYSIS	= "Postilion:TrnRiskAnalysis";
	/** XML that conforms to the VehicleRentalData XSD. */
	public static final String	XML_VEHICLE_RENTAL_DATA	= "Postilion:VehicleRentalData";
	/** All Institution-defined payees configured in the Payments Engine (0310). */
	public static final String	RTE_STANDARD_PAYEES_INQUIRE	= "Postilion:RteStandardPayeesInquire";
	/** Adds an Institution-defined payee to a cardholder's payee list (0300). */
	public static final String	RTE_USER_PAYEES_ADD_STANDARD	= "Postilion:RteUserPayeesAddStandard";
	/** Adds a Customer-defined payee to a cardholder's payee list (0300). */
	public static final String	RTE_USER_PAYEES_ADD_SPECIFIC	= "Postilion:RteUserPayeesAddSpecific";
	/** All payees on a cardholder's payee list (0310). */
	public static final String	RTE_USER_PAYEES_INQUIRE	= "Postilion:RteUserPayeesInquire";
	/** Changes a Customer-defined payee on a cardholder's payee list (0300). */
	public static final String	RTE_USER_PAYEES_MODIFY	= "Postilion:RteUserPayeesModify";
	/** Adds a scheduled model that generates payment transactions (0300). */
	public static final String	RTE_USER_PAYMENTS_ADD	= "Postilion:RteUserPaymentsAdd";
	/** All scheduled models of a cardholder that generate payment transactions (0310). */
	public static final String	RTE_USER_PAYMENTS_INQUIRE	= "Postilion:RteUserPaymentsInquire";
	/** Changes a scheduled model that generates payment transactions (0300). */
	public static final String	RTE_USER_PAYMENTS_MODIFY	= "Postilion:RteUserPaymentsModify";
	/** Adds a scheduled model that generates cardholder-accounts transfer transactions (0300). */
	public static final String	RTE_USER_TRANSFER_ADD	= "Postilion:RteUserTransferAdd";
	/** All scheduled models of a cardholder that generate transfer transactions (0310). */
	public static final String	RTE_USER_TRANSFER_INQUIRE	= "Postilion:RteUserTransferInquire";
	/** Changes a scheduled model that generates transfer transactions (0300). */
	public static final String	RTE_USER_TRANSFER_MODIFY	= "Postilion:RteUserTransferModify";

	private StructuredDataKey()
	{
	}
}
