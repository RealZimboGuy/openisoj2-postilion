package org.bitbucket.openisoj2.postilion.values;

/**
 * Field 70 - Network Management Information Code.
 * <p>
 * Values as listed in the Transaction Manager Interface Specification v5.6.
 */
public final class NetworkManagementCode
{
	/** Sign on */
	public static final String	_001_SIGN_ON	= "001";
	/** Sign off */
	public static final String	_002_SIGN_OFF	= "002";
	/** Target system unavailable */
	public static final String	_003_TARGET_SYSTEM_UNAVAILABLE	= "003";
	/** Message originator's system in back-up mode */
	public static final String	_004_MESSAGE_ORIGINATORS_SYSTEM_IN_BACK_UP_MODE	= "004";
	/** Special instructions */
	public static final String	_005_SPECIAL_INSTRUCTIONS	= "005";
	/** Initiate alternate routing */
	public static final String	_006_INITIATE_ALTERNATE_ROUTING	= "006";
	/** Key change */
	public static final String	_101_KEY_CHANGE	= "101";
	/** Security alert */
	public static final String	_102_SECURITY_ALERT	= "102";
	/** Password change */
	public static final String	_103_PASSWORD_CHANGE	= "103";
	/** Device authentication */
	public static final String	_104_DEVICE_AUTHENTICATION	= "104";
	/** Certificate change */
	public static final String	_105_CERTIFICATE_CHANGE	= "105";
	/** Initiate cutoff */
	public static final String	_201_INITIATE_CUTOFF	= "201";
	/** Cutoff complete */
	public static final String	_202_CUTOFF_COMPLETE	= "202";
	/** Echo test */
	public static final String	_301_ECHO_TEST	= "301";
	/** Signed On State test. Reserved for Transaction Manager use */
	public static final String	_302_SIGNED_ON_STATE_TEST	= "302";
	/** Configuration Update */
	public static final String	_401_CONFIGURATION_UPDATE	= "401";
	/** Text */
	public static final String	_999_TEXT	= "999";

	private NetworkManagementCode()
	{
	}
}
