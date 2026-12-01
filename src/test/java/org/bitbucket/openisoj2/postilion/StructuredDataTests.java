package org.bitbucket.openisoj2.postilion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.nio.charset.Charset;

import org.bitbucket.openisoj2.postilion.structdata.StructuredData;
import org.bitbucket.openisoj2.postilion.values.MetaDataFlag;
import org.bitbucket.openisoj2.postilion.values.PostilionTm;
import org.bitbucket.openisoj2.postilion.values.StructuredDataKey;
import org.junit.Test;

public class StructuredDataTests
{
	@Test
	public void testPacking() throws Exception
	{
		StructuredData sData = new StructuredData();
		sData.put("TestTag", "TestValue");
		assertEquals("17TestTag19TestValue", sData.toMsg());
	}

	@Test
	public void testMultiplePacking() throws Exception
	{
		StructuredData sData = new StructuredData();
		sData.put("Tag1", "Value1");
		sData.put("Tag2", "Value2");
		assertEquals("14Tag116Value114Tag216Value2", sData.toMsg());
	}

	@Test
	public void testUnpacking() throws Exception
	{
		StructuredData sData = new StructuredData(
				"14Tag116Value114Tag210");
		assertEquals(2, sData.size());
		assertEquals("Value1", sData.get("Tag1"));
		assertEquals("", sData.get("Tag2"));
	}

	@Test
	public void testLongValueUsesMoreLengthDigits() throws Exception
	{
		StringBuilder value = new StringBuilder();
		for (int i = 0; i < 1234; i++)
			value.append('x');
		StructuredData sData = new StructuredData();
		sData.put("K", value.toString());
		String packed = sData.toMsg();
		assertTrue(packed.startsWith("11K41234xxx"));
		assertEquals(value.toString(), new StructuredData(packed).get("K"));
	}

	/** The example given in the specification for the metadata key. */
	@Test
	public void testSpecificationExample() throws Exception
	{
		String example = "210CustomKey416Value4210CustomKey516Value5210CustomKey616Value6"
				+ "210CustomKey316Value3210CustomKey216Value2210CustomKey116Value1"
				+ "218Postilion:MetaData298210CustomKey61222210CustomKey51214"
				+ "210CustomKey4117210CustomKey3112210CustomKey2113210CustomKey1111";
		StructuredData sData = new StructuredData(example);
		assertEquals(7, sData.size());
		assertEquals("Value4", sData.get("CustomKey4"));

		StructuredData metaData = sData.getNested(StructuredDataKey.META_DATA);
		assertEquals("22", metaData.get("CustomKey6"));
		assertEquals("14", metaData.get("CustomKey5"));
		assertEquals("7", metaData.get("CustomKey4"));
		assertEquals("2", metaData.get("CustomKey3"));
		assertEquals("3", metaData.get("CustomKey2"));
		assertEquals("1", metaData.get("CustomKey1"));
		assertEquals(Integer.parseInt(metaData.get("CustomKey4")),
				MetaDataFlag.PERSIST | MetaDataFlag.SENSITIVE
						| MetaDataFlag.STORED_ENCRYPTED);
		assertEquals(example, sData.toMsg());
	}

	@Test
	public void testNested() throws Exception
	{
		StructuredData tm = new StructuredData();
		tm.put(PostilionTm.KEY_T2_IND, "10");
		tm.put(PostilionTm.KEY_ROUTE_IND,
				PostilionTm.ROUTE_IND_1_ROUTE_ADMIN_TO_ORIGINAL_DESTINATION);

		StructuredData sData = new StructuredData();
		sData.putNested(StructuredDataKey.TM, tm);
		assertEquals("212Postilion:TM22415T2Ind121018RouteInd111", sData.toMsg());

		StructuredData unpacked = new StructuredData(sData.toMsg());
		assertEquals("10",
				unpacked.getNested(StructuredDataKey.TM).get(PostilionTm.KEY_T2_IND));
		assertNull(unpacked.getNested("NotThere"));
	}

	@Test
	public void testLengthsCountBytesNotCharacters() throws Exception
	{
		StructuredData sData = new StructuredData();
		sData.put("Name", "Zoë Müller");
		sData.put("After", "x");
		// 10 characters, 12 bytes in UTF-8
		assertEquals("14Name212Zoë Müller15After11x", sData.toMsg());

		StructuredData unpacked = new StructuredData(sData.toMsg());
		assertEquals("Zoë Müller", unpacked.get("Name"));
		assertEquals("x", unpacked.get("After"));
	}

	@Test
	public void testOtherCharacterSet() throws Exception
	{
		Charset cp1256 = Charset.forName("windows-1256");
		StructuredData sData = new StructuredData(cp1256);
		sData.put("Name", "مرحبا");
		// one byte per character in windows-1256
		assertEquals("14Name15مرحبا", sData.toMsg());

		StructuredData unpacked = new StructuredData(cp1256);
		unpacked.unpack(sData.toMsg());
		assertEquals("مرحبا", unpacked.get("Name"));
	}

	@Test
	public void testNonAsciiSurvivesAMessageRoundTrip() throws Exception
	{
		StructuredData sData = new StructuredData();
		sData.put("Name", "Zoë Müller");
		sData.put("Arabic", "مرحبا");
		sData.put("After", "x");

		Iso8583Postilion msg = new Iso8583Postilion();
		msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
		msg.setStructuredData(sData);
		msg.setPrivate(Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE, "3040");

		Iso8583Postilion unpacked = new Iso8583Postilion(msg.toMsg());
		StructuredData result = unpacked.getStructuredData();
		assertEquals("Zoë Müller", result.get("Name"));
		assertEquals("مرحبا", result.get("Arabic"));
		assertEquals("x", result.get("After"));
		// the field that follows must not be disturbed
		assertEquals("3040", unpacked.getPrivate(
				Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE));
	}

	@Test
	public void testExtendedLengthFormatForLargeData() throws Exception
	{
		StringBuilder value = new StringBuilder();
		for (int i = 0; i < 150000; i++)
			value.append((char) ('a' + i % 26));
		StructuredData sData = new StructuredData();
		sData.put("Big", value.toString());
		String structured = sData.toMsg();
		assertEquals(150000 + 12, structured.length());

		Iso8583Postilion msg = new Iso8583Postilion();
		msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
		msg.setStructuredData(sData);
		msg.setPrivate(Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE, "3040");
		byte[] packed = msg.toMsg();

		// msg type, 16 byte bitmap, 6 digit length of field 127, 8 byte bitmap
		int start = 4 + 16 + 6 + 8;
		for (int i = 0; i < 5; i++)
			assertEquals(0xff, packed[start + i] & 0xff);
		assertEquals("6150012", new String(packed, start + 5, 7, "ISO-8859-1"));

		Iso8583Postilion unpacked = new Iso8583Postilion(packed);
		assertEquals(value.toString(), unpacked.getStructuredData().get("Big"));
		assertEquals("3040", unpacked.getPrivate(
				Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE));
	}

	@Test
	public void testStandardLengthFormatUpTo99999() throws Exception
	{
		StringBuilder raw = new StringBuilder("11K599992");
		while (raw.length() < 99999)
			raw.append('x');
		Iso8583Postilion msg = new Iso8583Postilion();
		msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
		msg.setPrivate(Iso8583Postilion.PrivateBits._022_STRUCTURED_DATA, raw.toString());
		byte[] packed = msg.toMsg();
		assertEquals("99999", new String(packed, 4 + 16 + 6 + 8, 5, "ISO-8859-1"));
		assertEquals(raw.toString(), new Iso8583Postilion(packed).getPrivate(
				Iso8583Postilion.PrivateBits._022_STRUCTURED_DATA));
	}

	@Test(expected = IllegalArgumentException.class)
	public void testMalformedDataIsRejected() throws Exception
	{
		new StructuredData("this is not structured data");
	}

	@Test(expected = IllegalArgumentException.class)
	public void testTruncatedDataIsRejected() throws Exception
	{
		new StructuredData("14Tag116Val");
	}
}
