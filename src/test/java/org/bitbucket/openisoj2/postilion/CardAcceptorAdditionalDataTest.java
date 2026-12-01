package org.bitbucket.openisoj2.postilion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.bitbucket.openisoj2.core.exceptions.FieldFormatException;
import org.bitbucket.openisoj2.postilion.fields.CardAcceptorAdditionalData;
import org.junit.Test;

/**
 * Field 127.49 - Card Acceptor Additional Data, a bitmap message of 15
 * subfields.
 */
public class CardAcceptorAdditionalDataTest
{
	private static final String	NL	= System.getProperty("line.separator");

	private static CardAcceptorAdditionalData full() throws Exception
	{
		CardAcceptorAdditionalData data = new CardAcceptorAdditionalData();
		data.setCardAcceptorPhoneNumber("+263 4 700000");
		data.setStreetAddress("1 Samora Machel Avenue");
		data.setRetailerPhoneNumber("+263 4 700001");
		data.setCountrySubdivisionCode("HA");
		data.setUrl("https://www.example.com/shop");
		data.setCustomerServicePhoneNumber("+263 4 700002");
		data.setAdditionalContactInformation("Mon-Fri 8am-5pm");
		data.setTaxId("TAX-1234567");
		data.setPartnerIdCode("PARTNR");
		data.setServiceLocationCityName("Harare");
		data.setServiceLocationCountrySubdivisionCode("HA");
		data.setServiceLocationCountryCode("716");
		data.setServiceLocationPostalCode("00263");
		data.setCardAcceptorGeographicCoordinates("-17.8292,31.0522");
		data.setServiceLocationGeographicCoordinates("-17.8250,31.0335");
		return data;
	}

	@Test
	public void packsAsABitmapFollowedByTheSubfields() throws Exception
	{
		CardAcceptorAdditionalData data = new CardAcceptorAdditionalData();
		data.setCardAcceptorPhoneNumber("0123456789");
		data.setCountrySubdivisionCode("HA");
		data.setUrl("example.com");
		data.setServiceLocationCountryCode("716");

		byte[] packed = data.pack().getBytes(CardAcceptorAdditionalData.ENCODING);
		// bits 2, 5 and 6 in the first byte, bit 13 in the second
		assertEquals(0x4c, packed[0] & 0xff);
		assertEquals(0x08, packed[1] & 0xff);
		for (int i = 2; i < 8; i++)
			assertEquals(0, packed[i]);
		// LLVAR, fixed 3 (space-filled), LLLVAR, fixed 3
		assertEquals("100123456789" + "HA " + "011example.com" + "716",
				new String(packed, 8, packed.length - 8, "ISO-8859-1"));
	}

	@Test
	public void everySubfieldRoundTrips() throws Exception
	{
		CardAcceptorAdditionalData unpacked = new CardAcceptorAdditionalData(
				full().pack());
		assertEquals("+263 4 700000", unpacked.getCardAcceptorPhoneNumber());
		assertEquals("1 Samora Machel Avenue", unpacked.getStreetAddress());
		assertEquals("+263 4 700001", unpacked.getRetailerPhoneNumber());
		assertEquals("HA ", unpacked.getCountrySubdivisionCode());
		assertEquals("https://www.example.com/shop", unpacked.getUrl());
		assertEquals("+263 4 700002", unpacked.getCustomerServicePhoneNumber());
		assertEquals("Mon-Fri 8am-5pm", unpacked.getAdditionalContactInformation());
		assertEquals("TAX-1234567", unpacked.getTaxId());
		assertEquals("PARTNR", unpacked.getPartnerIdCode());
		assertEquals("Harare", unpacked.getServiceLocationCityName());
		assertEquals("HA ", unpacked.getServiceLocationCountrySubdivisionCode());
		assertEquals("716", unpacked.getServiceLocationCountryCode());
		assertEquals("00263", unpacked.getServiceLocationPostalCode());
		assertEquals("-17.8292,31.0522", unpacked.getCardAcceptorGeographicCoordinates());
		assertEquals("-17.8250,31.0335", unpacked.getServiceLocationGeographicCoordinates());
		for (int subfield = 2; subfield <= 16; subfield++)
			assertTrue("subfield " + subfield, unpacked.isFieldSet(subfield));
	}

	@Test
	public void subfieldsThatAreNotSetAreNotPacked() throws Exception
	{
		CardAcceptorAdditionalData data = new CardAcceptorAdditionalData();
		data.setTaxId("TAX-1");
		CardAcceptorAdditionalData unpacked = new CardAcceptorAdditionalData(
				data.pack());
		assertEquals("TAX-1", unpacked.getTaxId());
		assertNull(unpacked.getUrl());
		assertFalse(unpacked.isFieldSet(CardAcceptorAdditionalData.Bit._006_URL));
	}

	@Test
	public void maximumLengthsAreEnforced() throws Exception
	{
		int[][] limits = { { 2, 16 }, { 3, 99 }, { 4, 16 }, { 6, 255 },
				{ 7, 16 }, { 8, 25 }, { 9, 21 }, { 10, 6 }, { 11, 13 },
				{ 14, 10 }, { 15, 20 }, { 16, 20 } };
		for (int[] limit : limits)
		{
			StringBuilder value = new StringBuilder();
			for (int i = 0; i < limit[1]; i++)
				value.append('x');

			CardAcceptorAdditionalData data = new CardAcceptorAdditionalData();
			data.set(limit[0], value.toString());
			assertEquals("subfield " + limit[0], value.toString(),
					new CardAcceptorAdditionalData(data.pack()).get(limit[0]));

			data.set(limit[0], value + "x");
			try
			{
				data.pack();
				fail("subfield " + limit[0] + " should be limited to "
						+ limit[1]);
			}
			catch (FieldFormatException expected)
			{
			}
		}
	}

	@Test(expected = IllegalArgumentException.class)
	public void fixedSubfieldsAreAtMost3Characters() throws Exception
	{
		new CardAcceptorAdditionalData().setServiceLocationCountryCode("7160");
	}

	@Test
	public void nationalCharactersAreKept() throws Exception
	{
		CardAcceptorAdditionalData data = new CardAcceptorAdditionalData();
		data.setStreetAddress("شارع 1");
		assertEquals("شارع 1",
				new CardAcceptorAdditionalData(data.pack()).getStreetAddress());
	}

	@Test
	public void roundTripsInsideAMessage() throws Exception
	{
		Iso8583Postilion msg = new Iso8583Postilion();
		msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
		msg.set(Iso8583Postilion.Bit._003_PROC_CODE, "000000");
		msg.setPrivate(Iso8583Postilion.PrivateBits._002_SWITCH_KEY, "KEY");
		msg.setCardAcceptorAdditionalData(full());
		msg.setPrivate(Iso8583Postilion.PrivateBits._058_CORRELATION_ID, "abc-123");

		Iso8583Postilion unpacked = new Iso8583Postilion(msg.toMsg());
		CardAcceptorAdditionalData data = unpacked.getCardAcceptorAdditionalData();
		assertEquals("1 Samora Machel Avenue", data.getStreetAddress());
		assertEquals("-17.8250,31.0335", data.getServiceLocationGeographicCoordinates());
		assertEquals("KEY", unpacked.getPrivate(Iso8583Postilion.PrivateBits._002_SWITCH_KEY));
		assertEquals("abc-123", unpacked.getPrivate(Iso8583Postilion.PrivateBits._058_CORRELATION_ID));
	}

	@Test
	public void notSetReturnsNull() throws Exception
	{
		assertNull(new Iso8583Postilion().getCardAcceptorAdditionalData());
	}

	@Test
	public void displayedOneSubfieldPerLine() throws Exception
	{
		CardAcceptorAdditionalData data = new CardAcceptorAdditionalData();
		data.setCardAcceptorPhoneNumber("0123456789");
		data.setUrl("example.com");

		Iso8583Postilion msg = new Iso8583Postilion();
		msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
		msg.setCardAcceptorAdditionalData(data);

		String[] lines = msg.toString().split(NL);
		assertEquals(4, lines.length);
		assertEquals("   [L3Var  none    ..999 034] 127.049", lines[1]);
		assertEquals("      [002 Card Acceptor Phone Number] = [0123456789]", lines[2]);
		assertEquals("      [006 URL] = [example.com]", lines[3]);
	}
}
