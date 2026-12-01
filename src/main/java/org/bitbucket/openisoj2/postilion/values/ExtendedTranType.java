package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 127.33 - Extended Transaction Type.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class ExtendedTranType
{
	/** Membership sign-up */
	public static final String	_1000_MEMBERSHIP_SIGN_UP	= "1000";
	/** Bills retracted */
	public static final String	_1001_BILLS_RETRACTED	= "1001";
	/** IOU dispense */
	public static final String	_1002_IOU_DISPENSE	= "1002";
	/** Cash accepted */
	public static final String	_1003_CASH_ACCEPTED	= "1003";
	/** Rounding */
	public static final String	_1004_ROUNDING	= "1004";
	/** Fee reversal */
	public static final String	_1005_FEE_REVERSAL	= "1005";
	/** Change dispense from cash acceptor */
	public static final String	_1006_CHANGE_DISPENSE_FROM_CASH_ACCEPTOR	= "1006";
	/** Change dispense from canister */
	public static final String	_1007_CHANGE_DISPENSE_FROM_CANISTER	= "1007";
	/** Deposit envelope dispense */
	public static final String	_1008_DEPOSIT_ENVELOPE_DISPENSE	= "1008";
	/** Deposit with unknown amount */
	public static final String	_1009_DEPOSIT_WITH_UNKNOWN_AMOUNT	= "1009";
	/** Credit application */
	public static final String	_1010_CREDIT_APPLICATION	= "1010";
	/** Credit application pre-approval */
	public static final String	_1011_CREDIT_APPLICATION_PRE_APPROVAL	= "1011";
	/** Pre-approval credit offer acceptance */
	public static final String	_1012_PRE_APPROVAL_CREDIT_OFFER_ACCEPTANCE	= "1012";
	/** Remote key delivery - Public key request - Signature */
	public static final String	_1160_REMOTE_KEY_DELIVERY_PUBLIC_KEY_REQUEST_SIGNATURE	= "1160";
	/** Remote key delivery - Master key request - Signature */
	public static final String	_1161_REMOTE_KEY_DELIVERY_MASTER_KEY_REQUEST_SIGNATURE	= "1161";
	/** Remote key delivery - Master key verification - Signature */
	public static final String	_1162_REMOTE_KEY_DELIVERY_MASTER_KEY_VERIFICATION_SIGNATURE	= "1162";
	/** Remote key delivery - Public key request - Certificate */
	public static final String	_1170_REMOTE_KEY_DELIVERY_PUBLIC_KEY_REQUEST_CERTIFICATE	= "1170";
	/** Remote key delivery - Master key request - Certificate */
	public static final String	_1171_REMOTE_KEY_DELIVERY_MASTER_KEY_REQUEST_CERTIFICATE	= "1171";
	/** Remote key delivery - Master key verification - Certificate */
	public static final String	_1172_REMOTE_KEY_DELIVERY_MASTER_KEY_VERIFICATION_CERTIFICATE	= "1172";
	/** Remote key delivery - Master key exchange */
	public static final String	_1180_REMOTE_KEY_DELIVERY_MASTER_KEY_EXCHANGE	= "1180";
	/** Remote key delivery - Public key exchange */
	public static final String	_1181_REMOTE_KEY_DELIVERY_PUBLIC_KEY_EXCHANGE	= "1181";
	/** Remote key delivery - Master key update */
	public static final String	_1182_REMOTE_KEY_DELIVERY_MASTER_KEY_UPDATE	= "1182";
	/** Cash replenishment */
	public static final String	_2000_CASH_REPLENISHMENT	= "2000";
	/** Depositor cleanout */
	public static final String	_2001_DEPOSITOR_CLEANOUT	= "2001";
	/** Cash replenishment &amp; depositor cleanout */
	public static final String	_2002_CASH_REPLENISHMENT_AND_DEPOSITOR_CLEANOUT	= "2002";
	/** Suspect transaction - Bank saved */
	public static final String	_2003_SUSPECT_TRANSACTION	= "2003";
	/** Suspect transaction - Bank not saved */
	public static final String	_2004_SUSPECT_TRANSACTION	= "2004";
	/** Media totals printed */
	public static final String	_2005_MEDIA_TOTALS_PRINTED	= "2005";
	/** Card Capabilities Inquiry */
	public static final String	_2100_CARD_CAPABILITIES_INQUIRY	= "2100";
	/** Transaction Data Update (Transaction Confirmation) */
	public static final String	_2101_TRANSACTION_DATA_UPDATE	= "2101";
	/** Register Device */
	public static final String	_2111_REGISTER_DEVICE	= "2111";
	/** Advance Encryption Key */
	public static final String	_2112_ADVANCE_ENCRYPTION_KEY	= "2112";
	/** Transaction search */
	public static final String	_2115_TRANSACTION_SEARCH	= "2115";
	/** Bulk Token Creation (Online priority) */
	public static final String	_2200_BULK_TOKEN_CREATION	= "2200";
	/** Bulk Token Creation (Batch priority) */
	public static final String	_2201_BULK_TOKEN_CREATION	= "2201";
	/** Bulk Detokenization (Online priority) */
	public static final String	_2202_BULK_DETOKENIZATION	= "2202";
	/** Bulk Detokenization (Batch priority) */
	public static final String	_2203_BULK_DETOKENIZATION	= "2203";
	/** Retrieve PAN */
	public static final String	_2204_RETRIEVE_PAN	= "2204";
	/** Create Single Token */
	public static final String	_2205_CREATE_SINGLE_TOKEN	= "2205";
	/** Retrieve Token by Transaction Reference */
	public static final String	_2206_RETRIEVE_TOKEN_BY_TRANSACTION_REFERENCE	= "2206";
	/** Token create */
	public static final String	_2250_TOKEN_CREATE	= "2250";
	/** Token deactivate */
	public static final String	_2251_TOKEN_DEACTIVATE	= "2251";
	/** Token resume */
	public static final String	_2252_TOKEN_RESUME	= "2252";
	/** Token suspend */
	public static final String	_2253_TOKEN_SUSPEND	= "2253";
	/** Token replacement */
	public static final String	_2254_TOKEN_REPLACEMENT	= "2254";
	/** Token request */
	public static final String	_2255_TOKEN_REQUEST	= "2255";
	/** Activation code notification */
	public static final String	_2256_ACTIVATION_CODE_NOTIFICATION	= "2256";
	/** Tokenization complete */
	public static final String	_2257_TOKENIZATION_COMPLETE	= "2257";
	/** Token deleted from consumer device */
	public static final String	_2258_TOKEN_DELETED_FROM_CONSUMER_DEVICE	= "2258";
	/** Device provisioning result */
	public static final String	_2261_DEVICE_PROVISIONING_RESULT	= "2261";
	/** OTP verification result */
	public static final String	_2262_OTP_VERIFICATION_RESULT	= "2262";
	/** Call center activation */
	public static final String	_2263_CALL_CENTER_ACTIVATION	= "2263";
	/** Mobile banking app activation result */
	public static final String	_2264_MOBILE_BANKING_APP_ACTIVATION_RESULT	= "2264";
	/** Replenishment confirmation of limited use keys */
	public static final String	_2265_REPLENISHMENT_CONFIRMATION_OF_LIMITED_USE_KEYS	= "2265";
	/** Tokenization exception event */
	public static final String	_2266_TOKENIZATION_EXCEPTION_EVENT	= "2266";
	/** Device binding */
	public static final String	_2270_DEVICE_BINDING	= "2270";
	/** Device binding results */
	public static final String	_2271_DEVICE_BINDING_RESULTS	= "2271";
	/** OTP verification result - device binding */
	public static final String	_2272_OTP_VERIFICATION_RESULT_DEVICE_BINDING	= "2272";
	/** Call center step up - device binding */
	public static final String	_2273_CALL_CENTER_STEP_UP_DEVICE_BINDING	= "2273";
	/** Mobile banking app step up - device binding */
	public static final String	_2274_MOBILE_BANKING_APP_STEP_UP_DEVICE_BINDING	= "2274";
	/** Device binding removed */
	public static final String	_2275_DEVICE_BINDING_REMOVED	= "2275";
	/** Cardholder verification result */
	public static final String	_2276_CARDHOLDER_VERIFICATION_RESULT	= "2276";
	/** OTP verification result - cardholder verification */
	public static final String	_2277_OTP_VERIFICATION_RESULT_CARDHOLDER_VERIFICATION	= "2277";
	/** Call center step up - cardholder verification */
	public static final String	_2278_CALL_CENTER_STEP_UP_CARDHOLDER_VERIFICATION	= "2278";
	/** Mobile banking app step up â€“ cardholder verification */
	public static final String	_2279_MOBILE_BANKING_APP_STEP_UP_CARDHOLDER_VERIFICATION	= "2279";
	/** Device binding with FIDO intent */
	public static final String	_2280_DEVICE_BINDING_WITH_FIDO_INTENT	= "2280";
	/** Device binding implicit green flow */
	public static final String	_2281_DEVICE_BINDING_IMPLICIT_GREEN_FLOW	= "2281";
	/** Account device binding */
	public static final String	_2282_ACCOUNT_DEVICE_BINDING	= "2282";
	/** Account device binding removed */
	public static final String	_2283_ACCOUNT_DEVICE_BINDING_REMOVED	= "2283";
	/** Installment payment */
	public static final String	_2300_INSTALLMENT_PAYMENT	= "2300";
	/** Merchant-presented QR code transaction initiate */
	public static final String	_2400_MERCHANT_PRESENTED_QR_CODE_TRANSACTION_INITIATE	= "2400";
	/** Merchant-presented QR code transaction status */
	public static final String	_2401_MERCHANT_PRESENTED_QR_CODE_TRANSACTION_STATUS	= "2401";
	/** Merchant-presented QR code transaction cancellation */
	public static final String	_2402_MERCHANT_PRESENTED_QR_CODE_TRANSACTION_CANCELLATION	= "2402";
	/** Unblock PIN */
	public static final String	_3000_UNBLOCK_PIN	= "3000";
	/** PIN change failure */
	public static final String	_3001_PIN_CHANGE_FAILURE	= "3001";
	/** PIN unblock failure */
	public static final String	_3002_PIN_UNBLOCK_FAILURE	= "3002";
	/** PIN set */
	public static final String	_3003_PIN_SET	= "3003";
	/** PIN set failure */
	public static final String	_3004_PIN_SET_FAILURE	= "3004";
	/** EMV cryptogram validation */
	public static final String	_3010_EMV_CRYPTOGRAM_VALIDATION	= "3010";
	/** EMV transaction result */
	public static final String	_3011_EMV_TRANSACTION_RESULT	= "3011";
	/** Signature capture */
	public static final String	_3030_SIGNATURE_CAPTURE	= "3030";
	/** Signature lookup */
	public static final String	_3031_SIGNATURE_LOOKUP	= "3031";
	/** Card rate request */
	public static final String	_3040_CARD_RATE_REQUEST	= "3040";
	/** Charitable donation */
	public static final String	_3050_CHARITABLE_DONATION	= "3050";
	/** Card activation */
	public static final String	_3100_CARD_ACTIVATION	= "3100";
	/** Card deactivation */
	public static final String	_3101_CARD_DEACTIVATION	= "3101";
	/** Statement order */
	public static final String	_3200_STATEMENT_ORDER	= "3200";
	/** Check/cheque book order */
	public static final String	_3201_CHECK_CHEQUE_BOOK_ORDER	= "3201";
	/** Stop check/cheque */
	public static final String	_3202_STOP_CHECK_CHEQUE	= "3202";
	/** Currency Order */
	public static final String	_3203_CURRENCY_ORDER	= "3203";
	/** Customer update */
	public static final String	_3300_CUSTOMER_UPDATE	= "3300";
	/** Account update */
	public static final String	_3301_ACCOUNT_UPDATE	= "3301";
	/** Card update */
	public static final String	_3302_CARD_UPDATE	= "3302";
	/** Card request */
	public static final String	_3303_CARD_REQUEST	= "3303";
	/** Create stored value card order */
	public static final String	_3304_CREATE_STORED_VALUE_CARD_ORDER	= "3304";
	/** Activate stored value card order */
	public static final String	_3305_ACTIVATE_STORED_VALUE_CARD_ORDER	= "3305";
	/** Look up stored value card order */
	public static final String	_3306_LOOK_UP_STORED_VALUE_CARD_ORDER	= "3306";
	/** P2P registration */
	public static final String	_3400_P2P_REGISTRATION	= "3400";
	/** Fraud alert */
	public static final String	_4000_FRAUD_ALERT	= "4000";
	/** Suspect transaction */
	public static final String	_4001_SUSPECT_TRANSACTION	= "4001";
	/** Fraud advice */
	public static final String	_4002_FRAUD_ADVICE	= "4002";
	/** Transaction documentation retrieval request */
	public static final String	_4100_TRANSACTION_DOCUMENTATION_RETRIEVAL_REQUEST	= "4100";
	/** Chargeback */
	public static final String	_4101_CHARGEBACK	= "4101";
	/** Chargeback reversal */
	public static final String	_4102_CHARGEBACK_REVERSAL	= "4102";
	/** Representment */
	public static final String	_4103_REPRESENTMENT	= "4103";
	/** Arbitration chargeback */
	public static final String	_4104_ARBITRATION_CHARGEBACK	= "4104";
	/** Fee collection */
	public static final String	_4105_FEE_COLLECTION	= "4105";
	/** Funds disbursement */
	public static final String	_4106_FUNDS_DISBURSEMENT	= "4106";
	/** Administration text message */
	public static final String	_4107_ADMINISTRATION_TEXT_MESSAGE	= "4107";
	/** Retrieval confirmation */
	public static final String	_4108_RETRIEVAL_CONFIRMATION	= "4108";
	/** Rejection */
	public static final String	_4109_REJECTION	= "4109";
	/** Arbitration chargeback reversal */
	public static final String	_4110_ARBITRATION_CHARGEBACK_REVERSAL	= "4110";
	/** Representment reversal */
	public static final String	_4111_REPRESENTMENT_REVERSAL	= "4111";
	/** Fee collection reversal */
	public static final String	_4112_FEE_COLLECTION_REVERSAL	= "4112";
	/** Funds disbursement reversal */
	public static final String	_4113_FUNDS_DISBURSEMENT_REVERSAL	= "4113";
	/** Retrieval request reversal */
	public static final String	_4114_RETRIEVAL_REQUEST_REVERSAL	= "4114";
	/** Check/Cheque image retrieval */
	public static final String	_4200_CHECK_CHEQUE_IMAGE_RETRIEVAL	= "4200";
	/** Deposit receipt image retrieval */
	public static final String	_4201_DEPOSIT_RECEIPT_IMAGE_RETRIEVAL	= "4201";
	/** Statement image retrieval */
	public static final String	_4202_STATEMENT_IMAGE_RETRIEVAL	= "4202";
	/** Deposit image sub-item retrieval */
	public static final String	_4204_DEPOSIT_IMAGE_SUB_ITEM_RETRIEVAL	= "4204";
	/** Originator Unavailable */
	public static final String	_4205_ORIGINATOR_UNAVAILABLE	= "4205";
	/** Money order */
	public static final String	_6000_MONEY_ORDER	= "6000";
	/** Money transfer (domestic or international) */
	public static final String	_6001_MONEY_TRANSFER	= "6001";
	/** Money transfer inquiry */
	public static final String	_6002_MONEY_TRANSFER_INQUIRY	= "6002";
	/** Check/cheque cash inquiry */
	public static final String	_6003_CHECK_CHEQUE_CASH_INQUIRY	= "6003";
	/** Money transfer - Domestic / Person to person */
	public static final String	_6004_MONEY_TRANSFER_DOMESTIC_PERSON_TO_PERSON	= "6004";
	/** Money transfer - International / Account to account */
	public static final String	_6005_MONEY_TRANSFER_INTERNATIONAL_ACCOUNT_TO_ACCOUNT	= "6005";
	/** Non-money transfer */
	public static final String	_6006_NON_MONEY_TRANSFER	= "6006";
	/** Money transfer - Cash deposit */
	public static final String	_6007_MONEY_TRANSFER_CASH_DEPOSIT	= "6007";
	/** Money transfer - Funds transfer */
	public static final String	_6008_MONEY_TRANSFER_FUNDS_TRANSFER	= "6008";
	/** Money transfer - Bank initiated */
	public static final String	_6009_MONEY_TRANSFER_BANK_INITIATED	= "6009";
	/** Debit order */
	public static final String	_6010_DEBIT_ORDER	= "6010";
	/** Debit order inquiry */
	public static final String	_6011_DEBIT_ORDER_INQUIRY	= "6011";
	/** Future debit orders inquiry */
	public static final String	_6012_FUTURE_DEBIT_ORDERS_INQUIRY	= "6012";
	/** ACH Collection */
	public static final String	_6015_ACH_COLLECTION	= "6015";
	/** ACH Receipt */
	public static final String	_6016_ACH_RECEIPT	= "6016";
	/** ATM purchase */
	public static final String	_6020_ATM_PURCHASE	= "6020";
	/** Voucher purchase */
	public static final String	_6021_VOUCHER_PURCHASE	= "6021";
	/** Voucher purchase - Age related sale 16 */
	public static final String	_6022_VOUCHER_PURCHASE_AGE_RELATED_SALE_16	= "6022";
	/** Voucher purchase - Age related sale 18 */
	public static final String	_6023_VOUCHER_PURCHASE_AGE_RELATED_SALE_18	= "6023";
	/** Voucher Write-off */
	public static final String	_6024_VOUCHER_WRITE_OFF	= "6024";
	/** Fast Refund to same card */
	public static final String	_6030_FAST_REFUND_TO_SAME_CARD	= "6030";
	/** Check/cheque deposit with OCR entry */
	public static final String	_6100_CHECK_CHEQUE_DEPOSIT_WITH_OCR_ENTRY	= "6100";
	/** Check/cheque deposit with manual entry */
	public static final String	_6101_CHECK_CHEQUE_DEPOSIT_WITH_MANUAL_ENTRY	= "6101";
	/** Check/cheque deposit with OCR entry - Cash back to follow */
	public static final String	_6102_CHECK_CHEQUE_DEPOSIT_WITH_OCR_ENTRY_CASH_BACK	= "6102";
	/** Check/cheque deposit with manual entry - Cash back to follow */
	public static final String	_6103_CHECK_CHEQUE_DEPOSIT_WITH_MANUAL_ENTRY_CASH_BACK	= "6103";
	/** Cash deposit with bunch note acceptor */
	public static final String	_6110_CASH_DEPOSIT_WITH_BUNCH_NOTE_ACCEPTOR	= "6110";
	/** Offline funds load */
	public static final String	_6200_OFFLINE_FUNDS_LOAD	= "6200";
	/** Offline funds unload */
	public static final String	_6201_OFFLINE_FUNDS_UNLOAD	= "6201";
	/** Offline funds account synchronization */
	public static final String	_6202_OFFLINE_FUNDS_ACCOUNT_SYNCHRONIZATION	= "6202";
	/** Non-usage fee */
	public static final String	_6203_NON_USAGE_FEE	= "6203";
	/** Funding account credit */
	public static final String	_6204_FUNDING_ACCOUNT_CREDIT	= "6204";
	/** Funds unload */
	public static final String	_6205_FUNDS_UNLOAD	= "6205";
	/** Device binding with FIDO intent */
	public static final String	_6280_DEVICE_BINDING_WITH_FIDO_INTENT	= "6280";
	/** Device binding implicit green flow */
	public static final String	_6281_DEVICE_BINDING_IMPLICIT_GREEN_FLOW	= "6281";
	/** Loan activation */
	public static final String	_6300_LOAN_ACTIVATION	= "6300";
	/** Loan cancellation */
	public static final String	_6301_LOAN_CANCELLATION	= "6301";
	/** Prepay */
	public static final String	_6400_PREPAY	= "6400";
	/** Prepay - Anonymous voucher */
	public static final String	_6401_PREPAY_ANONYMOUS_VOUCHER	= "6401";
	/** Prepay - Consumer-specific voucher */
	public static final String	_6402_PREPAY_CONSUMER_SPECIFIC_VOUCHER	= "6402";
	/** Prepay - Electronic topup */
	public static final String	_6403_PREPAY_ELECTRONIC_TOPUP	= "6403";
	/** Prepay - Anonymous voucher reprint */
	public static final String	_6404_PREPAY_ANONYMOUS_VOUCHER_REPRINT	= "6404";
	/** Card activation with deposit verified by operator */
	public static final String	_6500_CARD_ACTIVATION_WITH_DEPOSIT_VERIFIED_BY_OPERATOR	= "6500";
	/** Deposit verified by operator */
	public static final String	_6501_DEPOSIT_VERIFIED_BY_OPERATOR	= "6501";
	/** Card deactivation with cash back */
	public static final String	_6502_CARD_DEACTIVATION_WITH_CASH_BACK	= "6502";
	/** Check/cheque guarantee for goods and services with cash back */
	public static final String	_6600_CHECK_CHEQUE_GUARANTEE_FOR_GOODS_AND_SERVICES_WITH	= "6600";
	/** Check/cheque verification for goods and services with cash back */
	public static final String	_6601_CHECK_CHEQUE_VERIFICATION_FOR_GOODS_AND_SERVICES_WITH	= "6601";
	/** Currency conversion lookup inquiry */
	public static final String	_6700_CURRENCY_CONVERSION_LOOKUP_INQUIRY	= "6700";
	/** P2P (Person to person) / wallet to wallet (account) transfer */
	public static final String	_6800_P2P	= "6800";
	/** P2P / wallet token to wallet token transfer */
	public static final String	_6801_P2P_WALLET_TOKEN_TO_WALLET_TOKEN_TRANSFER	= "6801";
	/** P2P voucher redemption / wallet cash-out */
	public static final String	_6802_P2P_VOUCHER_REDEMPTION_WALLET_CASH_OUT	= "6802";
	/** P2P voucher expiry */
	public static final String	_6803_P2P_VOUCHER_EXPIRY	= "6803";
	/** P2P inquiry */
	public static final String	_6804_P2P_INQUIRY	= "6804";
	/** Customer verification inquiry */
	public static final String	_7000_CUSTOMER_VERIFICATION_INQUIRY	= "7000";
	/** Customer linked account inquiry */
	public static final String	_7001_CUSTOMER_LINKED_ACCOUNT_INQUIRY	= "7001";
	/** Customer linked card inquiry */
	public static final String	_7002_CUSTOMER_LINKED_CARD_INQUIRY	= "7002";
	/** Customer inquiry */
	public static final String	_7003_CUSTOMER_INQUIRY	= "7003";
	/** Card linked account inquiry */
	public static final String	_7004_CARD_LINKED_ACCOUNT_INQUIRY	= "7004";
	/** Card inquiry */
	public static final String	_7005_CARD_INQUIRY	= "7005";
	/** Account linked customer inquiry */
	public static final String	_7006_ACCOUNT_LINKED_CUSTOMER_INQUIRY	= "7006";
	/** Account inquiry */
	public static final String	_7007_ACCOUNT_INQUIRY	= "7007";
	/** Account verification inquiry */
	public static final String	_7008_ACCOUNT_VERIFICATION_INQUIRY	= "7008";
	/** Authentication method inquiry */
	public static final String	_7009_AUTHENTICATION_METHOD_INQUIRY	= "7009";
	/** Statement image list inquiry */
	public static final String	_7010_STATEMENT_IMAGE_LIST_INQUIRY	= "7010";
	/** Stored value issuance verification */
	public static final String	_7011_STORED_VALUE_ISSUANCE_VERIFICATION	= "7011";
	/** Funds reserved pending management approval */
	public static final String	_7015_FUNDS_RESERVED_PENDING_MANAGEMENT_APPROVAL	= "7015";
	/** Fee collection */
	public static final String	_7050_FEE_COLLECTION	= "7050";
	/** Check/Cheque representment */
	public static final String	_7055_CHECK_CHEQUE_REPRESENTMENT	= "7055";
	/** Savings bond purchase */
	public static final String	_7060_SAVINGS_BOND_PURCHASE	= "7060";
	/** Payment between accounts held at different institutions */
	public static final String	_7100_PAYMENT_BETWEEN_ACCOUNTS_HELD_AT_DIFFERENT_INSTITUTIONS	= "7100";
	/** Bill payment by payment processor */
	public static final String	_7101_BILL_PAYMENT_BY_PAYMENT_PROCESSOR	= "7101";
	/** Bill payment by payment processor &amp; check/cheque issued */
	public static final String	_7102_BILL_PAYMENT_BY_PAYMENT_PROCESSOR_AND_CHECK_CHEQUE	= "7102";
	/** Bill payment by account owner's bank */
	public static final String	_7103_BILL_PAYMENT_BY_ACCOUNT_OWNERS_BANK	= "7103";
	/** Bill payment by account owner's bank &amp; check/cheque issued */
	public static final String	_7104_BILL_PAYMENT_BY_ACCOUNT_OWNERS_BANK_AND_CHECK	= "7104";
	/** Bill payment by ACH &amp; pre-defined payee details */
	public static final String	_7105_BILL_PAYMENT_BY_ACH_AND_PRE_DEFINED_PAYEE	= "7105";
	/** Bill payment by ACH &amp; user-supplied payee details */
	public static final String	_7106_BILL_PAYMENT_BY_ACH_AND_USER_SUPPLIED_PAYEE	= "7106";
	/** Tax payment, commercial account owner */
	public static final String	_7107_TAX_PAYMENT_COMMERCIAL_ACCOUNT_OWNER	= "7107";
	/** Payroll payment, commercial account owner */
	public static final String	_7108_PAYROLL_PAYMENT_COMMERCIAL_ACCOUNT_OWNER	= "7108";
	/** ACH pre-note */
	public static final String	_7109_ACH_PRE_NOTE	= "7109";
	/** Child support payment */
	public static final String	_7110_CHILD_SUPPORT_PAYMENT	= "7110";
	/** Healthcare benefit / Realtime substantiation */
	public static final String	_7111_HEALTHCARE_BENEFIT_REALTIME_SUBSTANTIATION	= "7111";
	/** Electronic check authorization */
	public static final String	_7112_ELECTRONIC_CHECK_AUTHORIZATION	= "7112";
	/** Electronic benefit transfer */
	public static final String	_7113_ELECTRONIC_BENEFIT_TRANSFER	= "7113";
	/** Authenticated collection */
	public static final String	_7114_AUTHENTICATED_COLLECTION	= "7114";
	/** Returned payment on account */
	public static final String	_7115_RETURNED_PAYMENT_ON_ACCOUNT	= "7115";
	/** Payment on account with cash */
	public static final String	_7116_PAYMENT_ON_ACCOUNT_WITH_CASH	= "7116";
	/** Payment on account with check/cheque */
	public static final String	_7117_PAYMENT_ON_ACCOUNT_WITH_CHECK_CHEQUE	= "7117";
	/** Electronic check enrollment */
	public static final String	_7118_ELECTRONIC_CHECK_ENROLLMENT	= "7118";
	/** Cash deposit at POS */
	public static final String	_7119_CASH_DEPOSIT_AT_POS	= "7119";
	/** Fee inquiry - Cash withdrawal */
	public static final String	_7120_FEE_INQUIRY_CASH_WITHDRAWAL	= "7120";
	/** Fee inquiry - Balance inquiry */
	public static final String	_7121_FEE_INQUIRY_BALANCE_INQUIRY	= "7121";
	/** Fee inquiry - PIN unblock */
	public static final String	_7122_FEE_INQUIRY_PIN_UNBLOCK	= "7122";
	/** Fee inquiry - PIN change */
	public static final String	_7123_FEE_INQUIRY_PIN_CHANGE	= "7123";
	/** Token deactivate */
	public static final String	_7251_TOKEN_DEACTIVATE	= "7251";
	/** Token resume */
	public static final String	_7252_TOKEN_RESUME	= "7252";
	/** Token suspend */
	public static final String	_7253_TOKEN_SUSPEND	= "7253";
	/** Activation code notification */
	public static final String	_7256_ACTIVATION_CODE_NOTIFICATION	= "7256";
	/** Tokenization complete */
	public static final String	_7257_TOKENIZATION_COMPLETE	= "7257";
	/** Token eligibility */
	public static final String	_7259_TOKEN_ELIGIBILITY	= "7259";
	/** Token authorization */
	public static final String	_7260_TOKEN_AUTHORIZATION	= "7260";
	/** Tokenization exception event */
	public static final String	_7266_TOKENIZATION_EXCEPTION_EVENT	= "7266";
	/** Device binding */
	public static final String	_7270_DEVICE_BINDING	= "7270";
	/** Device binding removed */
	public static final String	_7275_DEVICE_BINDING_REMOVED	= "7275";
	/** Account device binding */
	public static final String	_7282_ACCOUNT_DEVICE_BINDING	= "7282";
	/** Account device binding removed */
	public static final String	_7283_ACCOUNT_DEVICE_BINDING_REMOVED	= "7283";
	/** Transaction documentation retrieval request */
	public static final String	_8100_TRANSACTION_DOCUMENTATION_RETRIEVAL_REQUEST	= "8100";
	/** Chargeback */
	public static final String	_8101_CHARGEBACK	= "8101";
	/** Chargeback reversal */
	public static final String	_8102_CHARGEBACK_REVERSAL	= "8102";
	/** Representment */
	public static final String	_8103_REPRESENTMENT	= "8103";
	/** Arbitration chargeback */
	public static final String	_8104_ARBITRATION_CHARGEBACK	= "8104";
	/** Fee collection */
	public static final String	_8105_FEE_COLLECTION	= "8105";
	/** Funds disbursement */
	public static final String	_8106_FUNDS_DISBURSEMENT	= "8106";
	/** Administration text message */
	public static final String	_8107_ADMINISTRATION_TEXT_MESSAGE	= "8107";
	/** Retrieval confirmation */
	public static final String	_8108_RETRIEVAL_CONFIRMATION	= "8108";
	/** Rejection */
	public static final String	_8109_REJECTION	= "8109";
	/** Arbitration chargeback reversal */
	public static final String	_8110_ARBITRATION_CHARGEBACK_REVERSAL	= "8110";
	/** Representment reversal */
	public static final String	_8111_REPRESENTMENT_REVERSAL	= "8111";
	/** Fee collection reversal */
	public static final String	_8112_FEE_COLLECTION_REVERSAL	= "8112";
	/** Funds disbursement reversal */
	public static final String	_8113_FUNDS_DISBURSEMENT_REVERSAL	= "8113";
	/** Retrieval request reversal */
	public static final String	_8114_RETRIEVAL_REQUEST_REVERSAL	= "8114";
	/** Adjustment */
	public static final String	_8115_ADJUSTMENT	= "8115";

	private ExtendedTranType()
	{
	}
}
