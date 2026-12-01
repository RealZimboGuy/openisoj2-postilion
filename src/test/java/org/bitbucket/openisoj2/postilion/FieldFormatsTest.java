package org.bitbucket.openisoj2.postilion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayOutputStream;

import org.bitbucket.openisoj2.core.exceptions.FieldFormatException;
import org.junit.Test;

/**
 * Field formats as defined in the Transaction Manager Interface Specification
 * v5.6.
 */
public class FieldFormatsTest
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

	/** The bytes of field 127, after its 6 digit length indicator. */
	private static String privateData(Iso8583Postilion msg) throws Exception
	{
		String packed = new String(msg.toMsg(), "ISO-8859-1");
		// msg type, 16 byte bitmap, field 3, 127 length, 8 byte 127 bitmap
		return packed.substring(4 + 16 + 6 + 6 + 8);
	}

	/**
	 * Builds a message whose field 127 holds a single subfield, packed
	 * exactly as given.
	 */
	private static Iso8583Postilion inbound(int privateField, String packed)
			throws Exception
	{
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		out.write("0200".getBytes("ISO-8859-1"));
		byte[] bitmap = new byte[16];
		bitmap[0] = (byte) 0xa0;
		bitmap[15] = 0x02;
		out.write(bitmap);
		out.write("000000".getBytes("ISO-8859-1"));
		byte[] privateBitmap = new byte[8];
		privateBitmap[(privateField - 1) / 8] = (byte) (0x80 >> ((privateField - 1) % 8));
		out.write(String.format("%06d", 8 + packed.length()).getBytes(
				"ISO-8859-1"));
		out.write(privateBitmap);
		out.write(packed.getBytes("ISO-8859-1"));
		return new Iso8583Postilion(out.toByteArray());
	}

	@Test
	public void field32And33AreAlphanumeric() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.set(Iso8583Postilion.Bit._032_ACQUIRING_INST_ID_CODE, "ABC123");
		msg.set(Iso8583Postilion.Bit._033_FORWARDING_INT_ID_CODE, "XYZ00000001");
		Iso8583Postilion unpacked = roundTrip(msg);
		assertEquals("ABC123",
				unpacked.get(Iso8583Postilion.Bit._032_ACQUIRING_INST_ID_CODE));
		assertEquals("XYZ00000001",
				unpacked.get(Iso8583Postilion.Bit._033_FORWARDING_INT_ID_CODE));
	}

	@Test(expected = FieldFormatException.class)
	public void field32IsAtMost11Characters() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.set(Iso8583Postilion.Bit._032_ACQUIRING_INST_ID_CODE, "123456789012");
		msg.toMsg();
	}

	@Test
	public void currencyCodesMayBeAlphabeticOrNumeric() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.set(Iso8583Postilion.Bit._049_TRAN_CURRENCY_CODE, "USD");
		msg.set(Iso8583Postilion.Bit._050_SETTLEMENT_CURRENCY_CODE, "840");
		Iso8583Postilion unpacked = roundTrip(msg);
		assertEquals("USD",
				unpacked.get(Iso8583Postilion.Bit._049_TRAN_CURRENCY_CODE));
		assertEquals("840",
				unpacked.get(Iso8583Postilion.Bit._050_SETTLEMENT_CURRENCY_CODE));
	}

	@Test
	public void field90IsAlphanumeric() throws Exception
	{
		Iso8583Postilion msg = request();
		String value = "0200123456010112000000000ABC12300000000000";
		msg.set(Iso8583Postilion.Bit._090_ORIGINAL_DATA_ELEMENTS, value);
		assertEquals(value,
				roundTrip(msg).get(Iso8583Postilion.Bit._090_ORIGINAL_DATA_ELEMENTS));
	}

	@Test
	public void field110EncryptionDataHasFiveLengthDigits() throws Exception
	{
		Iso8583Postilion msg = new Iso8583Postilion();
		msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
		String value = "pin\u0000\u0001data";
		msg.set(Iso8583Postilion.Bit._110_ENCRYPTION_DATA, value);
		String packed = new String(msg.toMsg(), "ISO-8859-1");
		// msg type and 16 byte bitmap, then field 110
		assertEquals("00009" + value, packed.substring(20, 34));
		assertEquals(value,
				roundTrip(msg).get(Iso8583Postilion.Bit._110_ENCRYPTION_DATA));
	}

	@Test
	public void field123PosDataCode() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.set(Iso8583Postilion.Bit._123_POS_DATA_CODE, "100010100110101");
		assertEquals("100010100110101",
				roundTrip(msg).get(Iso8583Postilion.Bit._123_POS_DATA_CODE));
	}

	@Test
	public void recordIdIsVariableLength() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.setPrivate(Iso8583Postilion.PrivateBits._021_RECORD_IDENTIFICATION, "ABC");
		assertEquals("03ABC", privateData(msg));
		assertEquals("ABC", roundTrip(msg).getPrivate(
				Iso8583Postilion.PrivateBits._021_RECORD_IDENTIFICATION));
		assertEquals("ABC", inbound(21, "03ABC").getPrivate(
				Iso8583Postilion.PrivateBits._021_RECORD_IDENTIFICATION));
	}

	@Test(expected = FieldFormatException.class)
	public void recordIdIsAtMost12Characters() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.setPrivate(Iso8583Postilion.PrivateBits._021_RECORD_IDENTIFICATION,
				"1234567890123");
		msg.toMsg();
	}

	@Test
	public void ucafDataHasTwoAsciiLengthDigitsAndBinaryData() throws Exception
	{
		Iso8583Postilion msg = request();
		// "2ABCD" as hex
		msg.setPrivate(Iso8583Postilion.PrivateBits._032_UCAF_DATA, "3241424344");
		assertEquals("052ABCD", privateData(msg));
		assertEquals("3241424344", roundTrip(msg).getPrivate(
				Iso8583Postilion.PrivateBits._032_UCAF_DATA));
		assertEquals("3241424344", inbound(32, "052ABCD").getPrivate(
				Iso8583Postilion.PrivateBits._032_UCAF_DATA));
	}

	@Test
	public void ucafDataIsAtMost33Bytes() throws Exception
	{
		StringBuilder hex = new StringBuilder();
		for (int i = 0; i < 33; i++)
			hex.append("41");
		Iso8583Postilion msg = request();
		msg.setPrivate(Iso8583Postilion.PrivateBits._032_UCAF_DATA, hex.toString());
		assertEquals(hex.toString(), roundTrip(msg).getPrivate(
				Iso8583Postilion.PrivateBits._032_UCAF_DATA));

		msg.setPrivate(Iso8583Postilion.PrivateBits._032_UCAF_DATA, hex + "41");
		try
		{
			msg.toMsg();
			fail("34 bytes should be rejected");
		}
		catch (FieldFormatException expected)
		{
		}
	}

	@Test
	public void originatingRemoteAddress() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.setPrivate(Iso8583Postilion.PrivateBits._041_ORIGINATING_REMOTE_ADDRESS,
				"10.0.0.1:5000");
		assertEquals("1310.0.0.1:5000", privateData(msg));
		assertEquals("10.0.0.1", inbound(41, "0810.0.0.1").getPrivate(
				Iso8583Postilion.PrivateBits._041_ORIGINATING_REMOTE_ADDRESS));
	}

	@Test
	public void transactionNumberIsUpTo20Digits() throws Exception
	{
		// Transaction Manager always sends 20 digits, left padded with zeroes
		Iso8583Postilion msg = inbound(42, "2000000000000000012345");
		assertEquals("00000000000000012345", msg.getPrivate(
				Iso8583Postilion.PrivateBits._042_TRANSACTION_NUMBER));

		Iso8583Postilion built = request();
		built.setPrivate(Iso8583Postilion.PrivateBits._042_TRANSACTION_NUMBER,
				"00000000000000012345");
		assertEquals("2000000000000000012345", privateData(built));
	}

	@Test
	public void dccStatusCodeHasThreeLengthDigits() throws Exception
	{
		Iso8583Postilion msg = request();
		msg.setPrivate(
				Iso8583Postilion.PrivateBits._048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE,
				"YYU");
		assertEquals("003YYU", privateData(msg));
	}

	@Test
	public void distributedContextHasFourLengthDigits() throws Exception
	{
		String json = "{\"DistributedTraceContext\":{\"traceId\":\"abc123\"}}";
		Iso8583Postilion msg = request();
		msg.setPrivate(Iso8583Postilion.PrivateBits._060_DISTRIBUTED_CONTEXT, json);
		assertEquals("0048" + json, privateData(msg));
		assertEquals(json, roundTrip(msg).getPrivate(
				Iso8583Postilion.PrivateBits._060_DISTRIBUTED_CONTEXT));
	}

	@Test
	public void everyPrivateFieldRoundTrips() throws Exception
	{
		String[] values = new String[61];
		values[2] = "0200:123456:0101120000";
		values[3] = "SrcNode     SinkNode    123456654321Totals      ";
		values[4] = "TERM0001000123OPER0001";
		values[5] = pad("1123456", 73);
		values[6] = "11";
		values[7] = "02000123NY";
		values[8] = "retention data";
		values[9] = "additional node data";
		values[10] = "123";
		values[11] = "0200:654321:0101110000";
		values[12] = "Terminal owner";
		values[13] = "06001123456789840";
		values[14] = "SPONSOR1";
		values[15] = "12345    1 Main Street";
		values[16] = "Y";
		values[17] = "Cardholder info";
		values[18] = "Validation data";
		values[19] = pad("BANK00001BRANCH", 31);
		values[20] = "20261201";
		values[21] = "RECORD01";
		values[22] = "14Tag116Value1";
		values[23] = pad("Payee name", 253);
		values[24] = "Payee reference";
		values[25] = "<IccData><IccRequest><AmountAuthorized>000000001000</AmountAuthorized></IccRequest></IccData>";
		values[26] = "OriginalNode";
		values[27] = "M";
		values[28] = "1234";
		values[29] = hex(40);
		values[30] = "2";
		values[31] = "ISSNET01";
		values[32] = "3241424344";
		values[33] = "3040";
		values[34] = "12";
		values[35] = "ACQNET01";
		values[36] = "CUSTOMER-1";
		values[37] = "9192";
		values[38] = "0";
		values[39] = "91";
		values[40] = "12M0213REF1234567890";
		values[41] = "10.0.0.1";
		values[42] = "00000000000000012345";
		values[43] = "0017";
		values[44] = "EXTENDED-TERMINAL-ID";
		values[45] = "EXTENDED-ACCEPTOR-ID";
		values[46] = "TERM0002";
		values[47] = "MERCHANT0000002";
		values[48] = "YYY";
		values[49] = "raw";
		values[50] = "Card application profile";
		values[51] = "12345678";
		values[52] = "{\"errorCode\":1}";
		values[53] = "RECON-0001";
		values[54] = "GROUP-0001";
		values[55] = "DEST-TERMINAL";
		values[56] = "DEST-ACCEPTOR";
		values[57] = "DESTACQ0001";
		values[58] = "0f8fad5b-d9cb-469f-a165-70867728950e";
		values[59] = "TOKEN1234567890";
		values[60] = "{\"DistributedTraceContext\":{\"traceId\":\"abc\"}}";

		Iso8583Postilion msg = request();
		for (int field = 2; field <= 60; field++)
			msg.setPrivate(field, values[field]);

		Iso8583Postilion unpacked = roundTrip(msg);
		for (int field = 2; field <= 60; field++)
		{
			assertTrue("127." + field, unpacked.isPrivateFieldSet(field));
			assertEquals("127." + field, values[field], unpacked.getPrivate(field));
		}
		assertEquals(msg.toString(), unpacked.toString());
	}

	@Test
	public void repeatAndIssuerMessageTypes() throws Exception
	{
		int[] types = { Iso8583Postilion.MsgType._0101_AUTH_REQ_REP,
				Iso8583Postilion.MsgType._0121_AUTH_ADV_REP,
				Iso8583Postilion.MsgType._0301_ACQUIRER_FILE_UPDATE_REQ_REP,
				Iso8583Postilion.MsgType._0321_ACQUIRER_FILE_UPDATE_ADV_REP,
				Iso8583Postilion.MsgType._0323_ISSUER_FILE_UPDATE_ADV_REP,
				Iso8583Postilion.MsgType._0401_ACQUIRER_REV_REQ_REP,
				Iso8583Postilion.MsgType._0501_ACQUIRER_RECONCILE_REQ_REP,
				Iso8583Postilion.MsgType._0502_ISSUER_RECONCILE_REQ,
				Iso8583Postilion.MsgType._0503_ISSUER_RECONCILE_REQ_REP,
				Iso8583Postilion.MsgType._0512_ISSUER_RECONCILE_REQ_RSP,
				Iso8583Postilion.MsgType._0522_ISSUER_RECONCILE_ADV,
				Iso8583Postilion.MsgType._0523_ISSUER_RECONCILE_ADV_REP,
				Iso8583Postilion.MsgType._0532_ISSUER_RECONCILE_ADV_RSP };
		String[] expected = { "0101", "0121", "0301", "0321", "0323", "0401",
				"0501", "0502", "0503", "0512", "0522", "0523", "0532" };
		for (int i = 0; i < types.length; i++)
		{
			Iso8583Postilion msg = new Iso8583Postilion();
			msg.setMsgType(types[i]);
			msg.set(Iso8583Postilion.Bit._003_PROC_CODE, "000000");
			byte[] packed = msg.toMsg();
			assertEquals(expected[i], new String(packed, 0, 4, "ISO-8859-1"));
			assertEquals(types[i], new Iso8583Postilion(packed).getMsgType());
		}
	}

	private static String pad(String value, int length)
	{
		StringBuilder sb = new StringBuilder(value);
		while (sb.length() < length)
			sb.append(' ');
		return sb.toString();
	}

	private static String hex(int bytes)
	{
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < bytes; i++)
			sb.append("AB");
		return sb.toString();
	}
}
