package org.bitbucket.openisoj2.postilion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.bitbucket.openisoj2.postilion.fields.*;
import org.bitbucket.openisoj2.postilion.values.*;
import org.junit.Test;

/**
 * The subfield layouts of the Transaction Manager Interface Specification
 * v5.6, each checked against the positions the specification gives.
 */
public class SubfieldsTest
{
	private static Iso8583Postilion roundTrip(Iso8583Postilion msg)
			throws Exception
	{
		return new Iso8583Postilion(msg.toMsg());
	}

	private static Iso8583Postilion request() throws Exception
	{
		Iso8583Postilion msg = new Iso8583Postilion();
		msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
		msg.set(Iso8583Postilion.Bit._003_PROC_CODE, "000000");
		return msg;
	}

	@Test
	public void routingInformation() throws Exception
	{
		RoutingInformation info = new RoutingInformation(
				"SrcNode     SinkNode    123456654321Totals      ");
		assertEquals("SrcNode", info.getSourceNode());
		assertEquals("SinkNode", info.getSinkNode());
		assertEquals("123456", info.getSourceSysTrace());
		assertEquals("654321", info.getSinkSysTrace());
		assertEquals("Totals", info.getTotalsGroup());
		assertEquals("SrcNode     SinkNode    123456654321Totals      ", info.toMsg());

		RoutingInformation built = new RoutingInformation();
		built.setSourceNode("A");
		built.setSinkNode("TwelveChars1");
		built.setSourceSysTrace("1");
		built.setSinkSysTrace("22");
		built.setTotalsGroup("G");
		assertEquals("A           TwelveChars1000001000022G           ", built.toMsg());

		Iso8583Postilion msg = request();
		msg.setRoutingInformation(built);
		assertEquals("TwelveChars1", roundTrip(msg).getRoutingInformation().getSinkNode());
	}

	@Test(expected = IllegalArgumentException.class)
	public void routingInformationMustBe48Characters()
	{
		new RoutingInformation("too short");
	}

	@Test
	public void posData() throws Exception
	{
		PosData data = new PosData("TERM0001000123OPER0001");
		assertEquals("TERM0001", data.getTerminalId());
		assertEquals("000123", data.getSequenceNumber());
		assertEquals("OPER0001", data.getOperatorId());

		PosData built = new PosData();
		built.setTerminalId("T1");
		built.setSequenceNumber("7");
		built.setOperatorId("OP");
		assertEquals("T1      000007OP      ", built.toMsg());
		assertEquals(PosData.LENGTH, built.toMsg().length());

		Iso8583Postilion msg = request();
		msg.setPosData(built);
		assertEquals("T1", roundTrip(msg).getPosData().getTerminalId());
	}

	@Test
	public void serviceStationData() throws Exception
	{
		ServiceStationData data = new ServiceStationData();
		data.setVehicleUsage("1");
		data.setOdometerReading("123456");
		data.getProducts().add(new ServiceStationData.Product("01", "00004500", "000000006750"));
		data.getProducts().add(new ServiceStationData.Product("02", "00001000", "000000001200"));
		String packed = data.toMsg();
		assertEquals(73, packed.length());
		assertEquals("1123456" + "0100004500000000006750" + "0200001000000000001200"
				+ "                      ", packed);

		Iso8583Postilion msg = request();
		msg.setServiceStationData(data);
		ServiceStationData unpacked = roundTrip(msg).getServiceStationData();
		assertEquals("1", unpacked.getVehicleUsage());
		assertEquals("123456", unpacked.getOdometerReading());
		assertEquals(2, unpacked.getProducts().size());
		assertEquals("02", unpacked.getProducts().get(1).getProductId());
		assertEquals("00001000", unpacked.getProducts().get(1).getLiterage());
		assertEquals("000000001200", unpacked.getProducts().get(1).getAmount());
	}

	@Test
	public void authorizationProfile() throws Exception
	{
		AuthorizationProfile profile = new AuthorizationProfile();
		profile.setAuthorizationReason(AuthorizationReason._3_TIMEOUT_STAND_IN);
		profile.setAuthorizationType("2");
		assertEquals("32", profile.toMsg());

		Iso8583Postilion msg = request();
		msg.setAuthorizationProfile(profile);
		AuthorizationProfile unpacked = roundTrip(msg).getAuthorizationProfile();
		assertEquals("3", unpacked.getAuthorizationReason());
		assertEquals("2", unpacked.getAuthorizationType());
	}

	@Test
	public void checkDataDriverLicense() throws Exception
	{
		CheckData data = new CheckData();
		data.setFormat(CheckData.FORMAT_00_DRIVER_LICENSE);
		data.setCheckNumber("000123");
		data.setStateCode("NY");
		data.setDateOfBirth("010280");
		data.setDriversLicenseNumber("D1234567");
		String packed = data.toMsg();
		assertEquals(40, packed.length());
		assertEquals("00000123NY010280D1234567                ", packed);

		Iso8583Postilion msg = request();
		msg.setCheckData(data);
		CheckData unpacked = roundTrip(msg).getCheckData();
		assertEquals("00", unpacked.getFormat());
		assertEquals("010280", unpacked.getDateOfBirth());
		assertEquals("D1234567", unpacked.getDriversLicenseNumber());
	}

	@Test
	public void checkDataFormattedMicr() throws Exception
	{
		CheckData data = new CheckData();
		data.setFormat(CheckData.FORMAT_01_FORMATTED_MICR);
		data.setCheckNumber("000123");
		data.setStateCode(null);
		data.setInstitutionCode("12345678");
		data.setMicrAccountNumber("9876543210");
		data.setZipCode("10001");
		assertEquals(43, data.toMsg().length());
		assertEquals("01000123  123456789876543210      10001    ", data.toMsg());

		data.setInstitutionCodeCheckDigit("7");
		assertEquals(44, data.toMsg().length());
		CheckData unpacked = new CheckData(data.toMsg());
		assertEquals("", unpacked.getStateCode());
		assertEquals("12345678", unpacked.getInstitutionCode());
		assertEquals("9876543210", unpacked.getMicrAccountNumber());
		assertEquals("10001", unpacked.getZipCode());
		assertEquals("7", unpacked.getInstitutionCodeCheckDigit());
	}

	@Test
	public void checkDataPlasticCardAndUnformattedMicr() throws Exception
	{
		CheckData plastic = new CheckData("02000123NY");
		assertEquals("000123", plastic.getCheckNumber());
		assertEquals("NY", plastic.getStateCode());
		assertEquals("02000123NY", plastic.toMsg());

		CheckData micr = new CheckData();
		micr.setFormat(CheckData.FORMAT_03_UNFORMATTED_MICR);
		micr.setMicrData("T123456789T 000123");
		assertEquals(67, micr.toMsg().length());
		assertEquals("T123456789T 000123", new CheckData(micr.toMsg()).getMicrData());
	}

	@Test(expected = IllegalArgumentException.class)
	public void checkDataUnknownFormat()
	{
		new CheckData("99000123NY");
	}

	@Test
	public void posGeographicData() throws Exception
	{
		PosGeographicData data = new PosGeographicData("06001123456789840");
		assertEquals("06", data.getStateCode());
		assertEquals("001", data.getCountyCode());
		assertEquals("123456789", data.getPostalServiceCode());
		assertEquals("840", data.getCountryCode());

		PosGeographicData built = new PosGeographicData();
		built.setPostalServiceCode("00263");
		built.setCountryCode("716");
		assertEquals("     00263    716", built.toMsg());

		Iso8583Postilion msg = request();
		msg.setPosGeographicData(built);
		PosGeographicData unpacked = roundTrip(msg).getPosGeographicData();
		assertEquals("", unpacked.getStateCode());
		assertEquals("00263", unpacked.getPostalServiceCode());
		assertEquals("716", unpacked.getCountryCode());
	}

	@Test
	public void addressVerificationData() throws Exception
	{
		AddressVerificationData data = new AddressVerificationData();
		data.setPostalCode("12345");
		assertEquals("12345    ", data.toMsg());

		data.setAddress("1 Main Street");
		assertEquals("12345    1 Main Street       ", data.toMsg());
		assertEquals(29, data.toMsg().length());

		Iso8583Postilion msg = request();
		msg.setAddressVerificationData(data);
		AddressVerificationData unpacked = roundTrip(msg).getAddressVerificationData();
		assertEquals("12345", unpacked.getPostalCode());
		assertEquals("1 Main Street", unpacked.getAddress());
		assertNull(new AddressVerificationData("12345    ").getAddress());
	}

	@Test
	public void bankDetails() throws Exception
	{
		BankDetails details = new BankDetails();
		details.setBankId("BANK1");
		details.setBranchId("BRANCH-001");
		assertEquals("BANK1    BRANCH-001            ", details.toMsg());
		assertEquals(31, details.toMsg().length());

		Iso8583Postilion msg = request();
		msg.setBankDetails(details);
		assertEquals("BRANCH-001", roundTrip(msg).getBankDetails().getBranchId());
	}

	@Test
	public void payeeNameAndAddress() throws Exception
	{
		PayeeNameAndAddress payee = new PayeeNameAndAddress();
		payee.setName("City Power");
		payee.setAddressLine1("1 Main Street");
		payee.setAddressLine2("Line 2");
		payee.setAddressLine3("Line 3");
		payee.setCity("Harare");
		payee.setRegion("Harare Province");
		payee.setPostalCode("00263");
		payee.setCountryCode("ZWE");
		payee.setPhone("+263 4 700000");
		String packed = payee.toMsg();
		assertEquals(253, packed.length());
		assertEquals("City Power", packed.substring(0, 35).trim());
		assertEquals("Harare", packed.substring(140, 175).trim());
		assertEquals("Harare Province", packed.substring(175, 195).trim());
		assertEquals("00263", packed.substring(195, 215).trim());
		assertEquals("ZWE", packed.substring(215, 218));
		assertEquals("+263 4 700000", packed.substring(218).trim());

		Iso8583Postilion msg = request();
		msg.setPayeeNameAndAddress(payee);
		PayeeNameAndAddress unpacked = roundTrip(msg).getPayeeNameAndAddress();
		assertEquals("City Power", unpacked.getName());
		assertEquals("Line 3", unpacked.getAddressLine3());
		assertEquals("ZWE", unpacked.getCountryCode());
		assertEquals("+263 4 700000", unpacked.getPhone());
	}

	@Test
	public void iccDataRequest() throws Exception
	{
		IccData icc = IccData.request();
		icc.set(IccData.Request.UNPREDICTABLE_NUMBER, "1A2B3C4D");
		icc.set(IccData.Request.AMOUNT_AUTHORIZED, "000000001000");
		icc.set(IccData.Request.ISSUER_ACTION_CODE_ONLINE, "FC68BC9800");
		icc.set(IccData.Request.ISSUER_ACTION_CODE_DEFAULT, "FC6824A800");
		icc.set(IccData.Request.CRYPTOGRAM, "0123456789ABCDEF");
		// written in the order of the specification, groups kept together
		assertEquals("<IccData><IccRequest>"
				+ "<AmountAuthorized>000000001000</AmountAuthorized>"
				+ "<Cryptogram>0123456789ABCDEF</Cryptogram>"
				+ "<IssuerActionCode><Default>FC6824A800</Default><Online>FC68BC9800</Online></IssuerActionCode>"
				+ "<UnpredictableNumber>1A2B3C4D</UnpredictableNumber>"
				+ "</IccRequest></IccData>", icc.toMsg());

		Iso8583Postilion msg = request();
		msg.setIccData(icc);
		IccData unpacked = roundTrip(msg).getIccData();
		assertFalse(unpacked.isResponse());
		assertEquals("000000001000", unpacked.get(IccData.Request.AMOUNT_AUTHORIZED));
		assertEquals("FC68BC9800", unpacked.get(IccData.Request.ISSUER_ACTION_CODE_ONLINE));
		assertEquals("1A2B3C4D", unpacked.get(IccData.Request.UNPREDICTABLE_NUMBER));
		assertNull(unpacked.get(IccData.Request.AMOUNT_OTHER));
		assertEquals(icc.toMsg(), unpacked.toMsg());
	}

	@Test
	public void iccDataResponse() throws Exception
	{
		IccData icc = new IccData(
				"<?xml version=\"1.0\"?>\n<IccData>\n  <IccResponse>\n"
						+ "    <IssuerAuthenticationData>0011223344556677</IssuerAuthenticationData>\n"
						+ "    <IssuerScriptTemplate1>9F180400000001|9F180400000002</IssuerScriptTemplate1>\n"
						+ "    <PostilionPrivateIccResponseData><ResponseCode>00</ResponseCode></PostilionPrivateIccResponseData>\n"
						+ "  </IccResponse>\n</IccData>");
		assertTrue(icc.isResponse());
		assertEquals("0011223344556677", icc.get(IccData.Response.ISSUER_AUTHENTICATION_DATA));
		assertEquals("9F180400000001|9F180400000002", icc.get(IccData.Response.ISSUER_SCRIPT_TEMPLATE_1));
		assertEquals("00", icc.get(IccData.Response.PRIVATE_RESPONSE_CODE));

		IccData built = IccData.response();
		built.set(IccData.Response.PRIVATE_RESPONSE_CODE, "00");
		built.set(IccData.Response.ISSUER_AUTHENTICATION_DATA, "0011223344556677");
		assertEquals("<IccData><IccResponse>"
				+ "<IssuerAuthenticationData>0011223344556677</IssuerAuthenticationData>"
				+ "<PostilionPrivateIccResponseData><ResponseCode>00</ResponseCode></PostilionPrivateIccResponseData>"
				+ "</IccResponse></IccData>", built.toMsg());
	}

	@Test(expected = IllegalArgumentException.class)
	public void iccDataMustHoldARequestOrResponse() throws Exception
	{
		new IccData("<IccData></IccData>");
	}

	@Test
	public void secure3DData() throws Exception
	{
		String xid = "0102030405060708090A0B0C0D0E0F1011121314";
		String cavv = "A1A2A3A4A5A6A7A8A9AAABACADAEAFB0B1B2B3B4";
		Secure3DData data = new Secure3DData();
		data.setTransactionIdentifier(xid);
		data.setCavv(cavv);
		assertEquals(xid + cavv, data.toMsg());

		Iso8583Postilion msg = request();
		msg.setSecure3DData(data);
		Secure3DData unpacked = roundTrip(msg).getSecure3DData();
		assertEquals(xid, unpacked.getTransactionIdentifier());
		assertEquals(cavv, unpacked.getCavv());

		Secure3DData shortCavv = new Secure3DData();
		shortCavv.setCavv("FF");
		assertEquals(80, shortCavv.toMsg().length());
		assertTrue(shortCavv.toMsg().endsWith("FF00000000000000000000000000000000000000"));
	}

	@Test
	public void ucafData() throws Exception
	{
		UcafData ucaf = new UcafData(
				UcafCollectionIndicator._2_FULL_AUTHENTICATION,
				"jJ81HADVRtXfCBATEp01CJUAAAA=");
		String hex = ucaf.toMsg();
		assertTrue(hex.startsWith("326A4A3831"));
		assertEquals(29 * 2, hex.length());

		Iso8583Postilion msg = request();
		msg.setUcafData(ucaf);
		UcafData unpacked = roundTrip(msg).getUcafData();
		assertEquals("2", unpacked.getCollectionIndicator());
		assertEquals("jJ81HADVRtXfCBATEp01CJUAAAA=", unpacked.getAuthenticationData());

		UcafData none = new UcafData(UcafCollectionIndicator._0_NO_AUTHENTICATION, null);
		assertEquals("30", none.toMsg());
		assertNull(new UcafData("30").getAuthenticationData());
	}

	@Test(expected = IllegalArgumentException.class)
	public void ucafAuthenticationDataIsAtMost32Characters()
	{
		new UcafData("2", "123456789012345678901234567890123").toMsg();
	}

	@Test
	public void accountTypeQualifiers() throws Exception
	{
		AccountTypeQualifiers qualifiers = new AccountTypeQualifiers();
		qualifiers.setFromAccountTypeQualifier(AccountTypeQualifier._1_PRIMARY_ACCOUNT);
		qualifiers.setToAccountTypeQualifier(AccountTypeQualifier._2_SECONDARY_ACCOUNT);
		assertEquals("12", qualifiers.toMsg());

		Iso8583Postilion msg = request();
		msg.setAccountTypeQualifiers(qualifiers);
		assertEquals("2", roundTrip(msg).getAccountTypeQualifiers().getToAccountTypeQualifier());
	}

	@Test
	public void additionalPosDataCode() throws Exception
	{
		AdditionalPosDataCode code = new AdditionalPosDataCode();
		code.setCvv2AvailabilityIndicator(Cvv2AvailabilityIndicator._9_NO_CVV2_VALUE_ON_CARD);
		assertEquals("9", code.toMsg());

		Iso8583Postilion msg = request();
		msg.setAdditionalPosDataCode(code);
		assertEquals("9", roundTrip(msg).getAdditionalPosDataCode().getCvv2AvailabilityIndicator());

		// positions the specification has not defined yet are kept
		AdditionalPosDataCode longer = new AdditionalPosDataCode("2AB");
		assertEquals("2", longer.getCvv2AvailabilityIndicator());
		assertEquals("AB", longer.getRemainder());
		assertEquals("2AB", longer.toMsg());
	}

	@Test
	public void transactionReference() throws Exception
	{
		TransactionReference refs = new TransactionReference();
		refs.getMatchingReferences().add("REF1234567890");
		refs.getMatchingReferences().add("REF2");
		refs.getOriginalReferences().add("ORIG1");
		refs.setPrioritizeOriginalRefs(true);
		assertEquals("12M0213REF123456789012M114REF212O015ORIG1222PrioritizeOriginalRefs111",
				refs.toMsg());

		Iso8583Postilion msg = request();
		msg.setTransactionReference(refs);
		TransactionReference unpacked = roundTrip(msg).getTransactionReference();
		assertEquals(2, unpacked.getMatchingReferences().size());
		assertEquals("REF2", unpacked.getMatchingReferences().get(1));
		assertEquals("ORIG1", unpacked.getOriginalReferences().get(0));
		assertTrue(unpacked.isPrioritizeOriginalRefs());

		assertFalse(new TransactionReference("12M014REF1").isPrioritizeOriginalRefs());
	}

	@Test(expected = IllegalArgumentException.class)
	public void transactionReferenceAllowsAtMost12References() throws Exception
	{
		TransactionReference refs = new TransactionReference();
		for (int i = 0; i < 7; i++)
		{
			refs.getMatchingReferences().add("M" + i);
			refs.getOriginalReferences().add("O" + i);
		}
		refs.toMsg();
	}

	@Test(expected = IllegalArgumentException.class)
	public void transactionReferenceMustNotContainAComma() throws Exception
	{
		TransactionReference refs = new TransactionReference();
		refs.getMatchingReferences().add("A,B");
		refs.toMsg();
	}

	@Test
	public void dccStatusCode() throws Exception
	{
		DccStatusCode status = new DccStatusCode();
		status.setDccAllowed(DccAllowedIndicator._Y_DCC_IS_ALLOWED_FOR_THIS_TRANSACTION);
		status.setDccAvailable("Y");
		status.setDccAccepted("U");
		assertEquals("YYU", status.toMsg());

		Iso8583Postilion msg = request();
		msg.setDccStatusCode(status);
		DccStatusCode unpacked = roundTrip(msg).getDccStatusCode();
		assertEquals("Y", unpacked.getDccAllowed());
		assertEquals("Y", unpacked.getDccAvailable());
		assertEquals("U", unpacked.getDccAccepted());
	}

	@Test
	public void distributedContext() throws Exception
	{
		DistributedContext context = DistributedContext.ofTraceId("4bf92f3577b34da6a3ce929d0e0e4736");
		assertEquals("{\"DistributedTraceContext\":{\"traceId\":\"4bf92f3577b34da6a3ce929d0e0e4736\"}}",
				context.toMsg());

		Iso8583Postilion msg = request();
		msg.setDistributedContext(context);
		assertEquals("4bf92f3577b34da6a3ce929d0e0e4736",
				roundTrip(msg).getDistributedContext().getTraceId());

		assertEquals("a\"b", new DistributedContext(
				"{ \"DistributedTraceContext\" : { \"traceId\" : \"a\\\"b\" } }").getTraceId());
	}

	@Test(expected = IllegalArgumentException.class)
	public void distributedContextMustHoldATraceId()
	{
		new DistributedContext("{}");
	}

	@Test
	public void posEntryMode() throws Exception
	{
		PosEntryMode mode = new PosEntryMode();
		mode.setPanEntryMode(PanEntryMode._05_INTEGRATED_CIRCUIT_CARD);
		mode.setPinEntryCapability(PinEntryCapability._1_TERMINAL_CAN_ACCEPT_PINS);
		assertEquals("051", mode.toMsg());

		Iso8583Postilion msg = request();
		msg.setPosEntryMode(mode);
		PosEntryMode unpacked = roundTrip(msg).getPosEntryMode();
		assertEquals("05", unpacked.getPanEntryMode());
		assertEquals("1", unpacked.getPinEntryCapability());
	}

	@Test
	public void serviceRestrictionCode() throws Exception
	{
		ServiceRestrictionCode code = new ServiceRestrictionCode("221");
		assertEquals("2", code.getAreaOfUsage());
		assertEquals("2", code.getAuthorizationProcessing());
		assertEquals("1", code.getServicesAndPinRequirements());

		Iso8583Postilion msg = request();
		msg.setServiceRestrictionCode(code);
		assertEquals("221", roundTrip(msg).getServiceRestrictionCode().toMsg());
	}

	@Test
	public void authorizationLifeCycleCode() throws Exception
	{
		AuthorizationLifeCycleCode code = new AuthorizationLifeCycleCode();
		code.setTimeCode("1");
		code.setTimeInterval("7");
		assertEquals("107", code.toMsg());

		Iso8583Postilion msg = request();
		msg.setAuthorizationLifeCycleCode(code);
		AuthorizationLifeCycleCode unpacked = roundTrip(msg).getAuthorizationLifeCycleCode();
		assertEquals("1", unpacked.getTimeCode());
		assertEquals("07", unpacked.getTimeInterval());
	}

	@Test
	public void replacementAmounts() throws Exception
	{
		ReplacementAmounts amounts = new ReplacementAmounts();
		amounts.setActualAmountTransaction("1000");
		amounts.setActualAmountSettlement("1000");
		amounts.setActualAmountTransactionFee("C00000050");
		amounts.setActualAmountSettlementFee("D00000025");
		assertEquals("000000001000000000001000C00000050D00000025", amounts.toMsg());
		assertEquals(42, amounts.toMsg().length());

		Iso8583Postilion msg = request();
		msg.setReplacementAmounts(amounts);
		ReplacementAmounts unpacked = roundTrip(msg).getReplacementAmounts();
		assertEquals("000000001000", unpacked.getActualAmountTransaction());
		assertEquals("D00000025", unpacked.getActualAmountSettlementFee());
	}

	@Test
	public void posDataCode() throws Exception
	{
		PosDataCode code = new PosDataCode();
		code.setCardDataInputCapability(CardDataInputCapability._5_MAGNETIC_STRIPE_KEY_ENTRY_AND_INTEGRATED_CIRCUIT_CARD);
		code.setCardholderAuthenticationCapability(CardholderAuthenticationCapability._1_PIN);
		code.setCardCaptureCapability(CardCaptureCapability._0_NONE);
		code.setOperatingEnvironment(OperatingEnvironment._1_ON_PREMISES_OF_CARD_ACCEPTOR_ATTENDED);
		code.setCardholderPresence(CardholderPresence._0_CARDHOLDER_PRESENT);
		code.setCardPresence(CardPresence._1_CARD_PRESENT);
		code.setCardDataInputMode(CardDataInputMode._5_INTEGRATED_CIRCUIT_CARD);
		code.setCardholderAuthenticationMethod(CardholderAuthenticationMethod._9_CONSUMER_DEVICE_CARDHOLDER_VERIFICATION);
		code.setCardholderAuthenticationEntity(CardholderAuthenticationEntity._1_INTEGRATED_CIRCUIT_CARD);
		code.setCardDataOutputCapability(CardDataOutputCapability._1_NONE);
		code.setTerminalOutputCapability(TerminalOutputCapability._4_PRINTING_AND_DISPLAY);
		code.setPinCaptureCapability(PinCaptureCapability._C_TWELVE_CHARACTERS);
		code.setTerminalOperator(TerminalOperator._1_CARD_ACCEPTOR_OPERATED);
		code.setTerminalType(TerminalType._01_POS_TERMINAL);
		assertEquals("5101015911" + "4C101", code.toMsg());
		assertEquals(15, code.toMsg().length());

		Iso8583Postilion msg = request();
		msg.setPosDataCode(code);
		PosDataCode unpacked = roundTrip(msg).getPosDataCode();
		assertEquals("5", unpacked.getCardDataInputCapability());
		assertEquals("9", unpacked.getCardholderAuthenticationMethod());
		assertEquals("C", unpacked.getPinCaptureCapability());
		assertEquals("01", unpacked.getTerminalType());
	}

	@Test
	public void linkedAccounts() throws Exception
	{
		LinkedAccounts accounts = new LinkedAccounts();
		accounts.getAccounts().add(new LinkedAccounts.Account("1234567890",
				AccountType._10_SAVINGS_DEFAULT, "840", "C000000150000"));
		accounts.getAccounts().add(new LinkedAccounts.Account("9876543210",
				AccountType._20_CHECK_CHEQUE_DEFAULT, "932", "D000000002500"));
		String packed = accounts.toMsg();
		assertEquals(92, packed.length());
		assertEquals("1234567890                  10840C000000150000", packed.substring(0, 46));

		Iso8583Postilion msg = request();
		msg.setLinkedAccounts(accounts);
		LinkedAccounts unpacked = roundTrip(msg).getLinkedAccounts();
		assertEquals(2, unpacked.getAccounts().size());
		assertEquals("9876543210", unpacked.getAccounts().get(1).getAccountId());
		assertEquals("20", unpacked.getAccounts().get(1).getAccountType());
		assertEquals("932", unpacked.getAccounts().get(1).getCurrencyCode());
		assertEquals("D000000002500", unpacked.getAccounts().get(1).getLedgerBalance());
	}

	@Test(expected = IllegalArgumentException.class)
	public void linkedAccountsMustBeWholeRecords()
	{
		new LinkedAccounts("1234567890");
	}

	@Test
	public void miniStatement() throws Exception
	{
		// the example given in the specification
		String example = "DATE_TIME|SEQ_NR|TRAN_TYPE|TRAN_AMOUNT~19971201123123|001234|01|000000005000~";
		MiniStatement statement = new MiniStatement(MiniStatement.TAG_DATE_TIME,
				MiniStatement.TAG_SEQ_NR, MiniStatement.TAG_TRAN_TYPE,
				MiniStatement.TAG_TRAN_AMOUNT);
		statement.addLine("19971201123123", "001234", "01", "000000005000");
		assertEquals(example, statement.toMsg());

		statement.addLine("19971202090000", "001235", "00", "000000001250");
		Iso8583Postilion msg = request();
		msg.setMiniStatement(statement);
		MiniStatement unpacked = roundTrip(msg).getMiniStatement();
		assertEquals(4, unpacked.getTags().size());
		assertEquals(2, unpacked.getLines().size());
		assertEquals("001235", unpacked.getLines().get(1).get(MiniStatement.TAG_SEQ_NR));
		assertEquals("000000001250", unpacked.getLines().get(1).get(MiniStatement.TAG_TRAN_AMOUNT));
	}

	@Test(expected = IllegalArgumentException.class)
	public void miniStatementLineMustMatchTheHeading()
	{
		MiniStatement.parse("DATE_TIME|SEQ_NR~19971201123123~");
	}

	@Test
	public void fieldsThatAreNotSetReturnNull() throws Exception
	{
		Iso8583Postilion msg = request();
		assertNull(msg.getRoutingInformation());
		assertNull(msg.getPosData());
		assertNull(msg.getIccData());
		assertNull(msg.getTransactionReference());
		assertNull(msg.getPosDataCode());
		assertNull(msg.getReplacementAmounts());
		assertNull(msg.getDistributedContext());
	}

	@Test(expected = IllegalArgumentException.class)
	public void valuesThatAreTooLongAreRejected()
	{
		PosData data = new PosData();
		data.setTerminalId("123456789");
		data.toMsg();
	}

	/** Values added to the specification since v5.5. */
	@Test
	public void valueConstants()
	{
		assertEquals("82", PanEntryMode._82_AUTO_ENTRY_VIA_SERVER);
		assertEquals("70", ResponseCode._70_DCC_OFFER);
		assertEquals("Y1", ResponseCode._Y1_OFFLINE_APPROVED);
		assertEquals("C0", ResponseCode._C0_UNACCEPTABLE_PIN);
		assertEquals("00", ResponseCode._00_APPROVED_OR_COMPLETED_SUCCESSFULLY);
		assertEquals("1381", MessageReasonCode._1381_FORCED_TRANSACTION_ACCEPTANCE);
		assertEquals("4358", MessageReasonCode._4358_APPROVED_TRANSACTION_DECLINED_AFTER_RISK_ANALYSIS);
		assertEquals("3040", ExtendedTranType._3040_CARD_RATE_REQUEST);
		assertEquals("9192", ExtendedResponseCode._9192_TIMED_OUT_WAITING_FOR_RESPONSE);
		assertEquals("0017", RoutingNetworkId._0017_VISA);
		assertEquals("301", NetworkManagementCode._301_ECHO_TEST);
		assertEquals("01", TranType._01_CASH_WITHDRAWAL);
		assertEquals("10", AccountType._10_SAVINGS_DEFAULT);
		assertEquals("53", AmountType._53_APPROVED);
		assertEquals("41", PosConditionCode._41_PARTIAL_APPROVAL_ALLOWED);
		assertEquals("28", TerminalType._28_SOFTWARE_POINT_OF_SALE);
		assertEquals("Y", AddressVerificationResult._Y_ADDRESS_AND_POSTAL_ZIP_CODE_MATCHES);
		assertEquals("M", CardVerificationResult._M_CVV2_VALID);
		assertEquals("2", Secure3DResult._2_3_D_SECURE_VALIDATION_PASSED_AUTHENTICATION);
		assertEquals("Postilion:TM", StructuredDataKey.TM);
		assertEquals("Postilion:CurrencyConvInfo", StructuredDataKey.XML_CURRENCY_CONV_INFO);
		assertEquals("RelTT", PostilionTm.KEY_REL_TT);
		assertEquals("TOK", TokenData.TOK);
		assertEquals("1", FileUpdateCode._1_ADD_RECORD);
	}
}
