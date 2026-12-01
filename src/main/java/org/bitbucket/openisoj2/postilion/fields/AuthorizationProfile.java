package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 127.6 - Authorization Profile.
 * <p>
 * Conditions under which authorization should be or was performed.
 */
public class AuthorizationProfile
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 2;

	private String	authorizationReason;
	private String	authorizationType;

	public AuthorizationProfile()
	{
	}

	public AuthorizationProfile(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.authorizationReason = FixedLayout.part(data, 0, 1);
		this.authorizationType = FixedLayout.part(data, 1, 1);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("authorizationReason", authorizationReason, 1));
		sb.append(FixedLayout.left("authorizationType", authorizationType, 1));
		return sb.toString();
	}

	/** The authorization reason (position 1), see org.bitbucket.openisoj2.postilion.values.AuthorizationReason. */
	public String getAuthorizationReason()
	{
		return authorizationReason;
	}

	public void setAuthorizationReason(String authorizationReason)
	{
		this.authorizationReason = authorizationReason;
	}

	/** The authorization type (position 2), see org.bitbucket.openisoj2.postilion.values.AuthorizationType. */
	public String getAuthorizationType()
	{
		return authorizationType;
	}

	public void setAuthorizationType(String authorizationType)
	{
		this.authorizationType = authorizationType;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
