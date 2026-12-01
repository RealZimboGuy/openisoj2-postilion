package org.bitbucket.openisoj2.postilion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.bitbucket.openisoj2.postilion.structdata.StructuredData;
import org.junit.Test;

public class ToStringTest {

    private static final String NL = System.getProperty("line.separator");

    private static String[] lines(Iso8583Postilion msg) {
        return msg.toString().split(NL);
    }

    @Test
    public void testPrivateFieldLines() throws Exception {
        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0810_NWRK_MNG_REQ_RSP);
        msg.set(Iso8583Postilion.Bit._039_RESPONSE_CODE, "00");
        msg.set(Iso8583Postilion.Bit._070_NETWORK_MANAGEMENT_INFORMATION_CODE, "301");
        msg.setPrivate(Iso8583Postilion.PrivateBits._002_SWITCH_KEY, "121123123213213");
        msg.setPrivate(Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE, "3040");

        String[] lines = lines(msg);
        assertEquals(5, lines.length);
        assertEquals("0810:", lines[0]);
        assertEquals("   [Fixed  an      2 002] 039 [00]", lines[1]);
        assertEquals("   [Fixed  n       3 003] 070 [301]", lines[2]);
        assertEquals("   [L2Var  ans      ..32 015] 127.002 [121123123213213]", lines[3]);
        assertEquals("   [Fixed  n           4 004] 127.033 [3040]", lines[4]);
    }

    @Test
    public void testLengthTypeShowsPackedLengthDigits() throws Exception {
        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
        msg.set(Iso8583Postilion.Bit._123_POS_DATA_CODE, "100010100110101");
        msg.setPrivate(Iso8583Postilion.PrivateBits._048_DYNAMIC_CURRENCY_CONVERSION_STATUS_CODE, "YYY");

        String[] lines = lines(msg);
        assertEquals("   [L3Var  an   ..15 015] 123 [100010100110101]", lines[1]);
        assertEquals("   [L3Var  an       ..99 003] 127.048 [YYY]", lines[2]);
    }

    @Test
    public void testStructuredData() throws Exception {
        StructuredData tm = new StructuredData();
        tm.put("T2Ind", "10");
        tm.put("RouteInd", "1");

        StructuredData structuredData = new StructuredData();
        structuredData.put("TEST", "myname");
        structuredData.put("Postilion:TM", tm.toMsg());
        structuredData.put("Empty", "");

        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
        msg.setStructuredData(structuredData);
        msg.setPrivate(Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE, "3040");

        String[] lines = lines(msg);
        assertEquals(8, lines.length);
        assertEquals("   [L5Var  none  ..99999 065] 127.022", lines[1]);
        assertEquals("      [TEST] = [myname]", lines[2]);
        assertEquals("      [Postilion:TM]", lines[3]);
        assertEquals("         [T2Ind] = [10]", lines[4]);
        assertEquals("         [RouteInd] = [1]", lines[5]);
        assertEquals("      [Empty] = []", lines[6]);
        assertEquals("   [Fixed  n           4 004] 127.033 [3040]", lines[7]);
    }

    @Test
    public void testUnparseableStructuredDataShowsRawValue() throws Exception {
        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
        msg.setPrivate(Iso8583Postilion.PrivateBits._022_STRUCTURED_DATA, "not structured");

        String[] lines = lines(msg);
        assertEquals(2, lines.length);
        assertEquals("   [L5Var  none  ..99999 014] 127.022 [not structured]", lines[1]);
    }

    @Test
    public void testTransactionReference() throws Exception {
        StructuredData refs = new StructuredData();
        refs.put("M0", "REF1234567890");

        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
        msg.setPrivate(Iso8583Postilion.PrivateBits._040_TRANSACTION_REFERENCE, refs.toMsg());

        String[] lines = lines(msg);
        assertEquals("   [L3Var  ans     ..512 020] 127.040", lines[1]);
        assertEquals("      [M0] = [REF1234567890]", lines[2]);
    }

    @Test
    public void testBinaryAndControlCharacters() throws Exception {
        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
        msg.setPrivate(Iso8583Postilion.PrivateBits._032_UCAF_DATA, "3241424344");
        msg.setPrivate(Iso8583Postilion.PrivateBits._049_CARD_ACCEPTOR_ADDITIONAL_DATA, "\u0000\u0001abc");

        String[] lines = lines(msg);
        assertEquals("   [L2Var  hex      ..33 005] 127.032 [3241424344]", lines[1]);
        assertEquals("   [L3Var  none    ..999 005] 127.049 [\\x00\\x01abc]", lines[2]);
    }

    @Test
    public void testUnpackedMessagePrintsTheSame() throws Exception {
        StructuredData structuredData = new StructuredData();
        structuredData.put("TEST", "myname");

        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0200_TRAN_REQ);
        msg.set(Iso8583Postilion.Bit._003_PROC_CODE, "010000");
        msg.setPrivate(Iso8583Postilion.PrivateBits._002_SWITCH_KEY, "123123123123");
        msg.setStructuredData(structuredData);

        String before = msg.toString();
        Iso8583Postilion unpacked = new Iso8583Postilion(msg.toMsg());

        assertEquals(before, unpacked.toString());
        assertFalse(before.contains("\t"));
        assertFalse(before.endsWith(NL));
    }

    @Test
    public void testField127IsNotSentOrPrintedWithoutPrivateFields() throws Exception {
        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0800_NWRK_MNG_REQ);
        msg.set(Iso8583Postilion.Bit._070_NETWORK_MANAGEMENT_INFORMATION_CODE, "301");
        String expected = "0800:" + NL + "   [Fixed  n       3 003] 070 [301]";

        byte[] packed = msg.toMsg();
        // msg type, 16 byte bitmap with only the extended bit and field 70, then field 70
        assertEquals(4 + 16 + 3, packed.length);
        assertEquals(0, packed[4 + 15]);
        assertFalse(msg.isFieldSet(Iso8583Postilion.Bit._127_POSTILION_PRIVATE_BITS));
        assertEquals(expected, msg.toString());
        assertEquals(expected, new Iso8583Postilion(packed).toString());
    }

    @Test
    public void testField127IsDroppedWhenItsLastPrivateFieldIsCleared() throws Exception {
        Iso8583Postilion msg = new Iso8583Postilion();
        msg.setMsgType(Iso8583Postilion.MsgType._0800_NWRK_MNG_REQ);
        msg.set(Iso8583Postilion.Bit._070_NETWORK_MANAGEMENT_INFORMATION_CODE, "301");
        msg.setPrivate(Iso8583Postilion.PrivateBits._002_SWITCH_KEY, "KEY");
        msg.setPrivate(Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE, "3040");

        msg.clearPrivateField(Iso8583Postilion.PrivateBits._002_SWITCH_KEY);
        assertTrue(msg.isFieldSet(Iso8583Postilion.Bit._127_POSTILION_PRIVATE_BITS));

        msg.clearPrivateField(Iso8583Postilion.PrivateBits._033_EXTENDED_TRAN_TYPE);
        assertFalse(msg.isFieldSet(Iso8583Postilion.Bit._127_POSTILION_PRIVATE_BITS));
        assertEquals("0800:" + NL + "   [Fixed  n       3 003] 070 [301]", msg.toString());
        assertEquals(4 + 16 + 3, msg.toMsg().length);
    }

    @Test
    public void testReceivedEmptyField127IsShown() throws Exception {
        // a message that really does carry field 127 with an empty bitmap
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        out.write("0800".getBytes("ISO-8859-1"));
        byte[] bitmap = new byte[16];
        bitmap[0] = (byte) 0x80;
        bitmap[8] = 0x04;
        bitmap[15] = 0x02;
        out.write(bitmap);
        out.write("301000008".getBytes("ISO-8859-1"));
        out.write(new byte[8]);

        String[] lines = lines(new Iso8583Postilion(out.toByteArray()));
        assertEquals(3, lines.length);
        assertEquals("   127 [no private fields set]", lines[2]);
    }

}
