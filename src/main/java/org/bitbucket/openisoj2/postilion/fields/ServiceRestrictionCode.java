package org.bitbucket.openisoj2.postilion.fields;

/**
 * Field 40 - Service Restriction Code.
 * <p>
 * An identification of geographic/service availability.
 */
public class ServiceRestrictionCode
{
	/** The length of the packed field. */
	public static final int	LENGTH	= 3;

	private String	areaOfUsage;
	private String	authorizationProcessing;
	private String	servicesAndPinRequirements;

	public ServiceRestrictionCode()
	{
	}

	public ServiceRestrictionCode(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.areaOfUsage = FixedLayout.part(data, 0, 1);
		this.authorizationProcessing = FixedLayout.part(data, 1, 1);
		this.servicesAndPinRequirements = FixedLayout.part(data, 2, 1);
	}

	public String toMsg()
	{
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("areaOfUsage", areaOfUsage, 1));
		sb.append(FixedLayout.left("authorizationProcessing", authorizationProcessing, 1));
		sb.append(FixedLayout.left("servicesAndPinRequirements", servicesAndPinRequirements, 1));
		return sb.toString();
	}

	/** The area of usage and whether the card has additional read facilities (position 1). */
	public String getAreaOfUsage()
	{
		return areaOfUsage;
	}

	public void setAreaOfUsage(String areaOfUsage)
	{
		this.areaOfUsage = areaOfUsage;
	}

	/** The authorization processing requirements for this card (position 2). */
	public String getAuthorizationProcessing()
	{
		return authorizationProcessing;
	}

	public void setAuthorizationProcessing(String authorizationProcessing)
	{
		this.authorizationProcessing = authorizationProcessing;
	}

	/** The range of services available and PIN requirements (position 3). */
	public String getServicesAndPinRequirements()
	{
		return servicesAndPinRequirements;
	}

	public void setServicesAndPinRequirements(String servicesAndPinRequirements)
	{
		this.servicesAndPinRequirements = servicesAndPinRequirements;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
