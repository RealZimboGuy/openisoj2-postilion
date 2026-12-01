package org.bitbucket.openisoj2.postilion.fields;

import java.util.ArrayList;
import java.util.List;

/**
 * Field 127.5 - Service Station Data (ans73).
 * <p>
 * Data passed from a service station, i.e. forecourt system, for forwarding
 * to the card issuer. Made up of 2 mandatory subfields and up to 3 fuel
 * products. Unused subfields contain spaces.
 */
public class ServiceStationData
{
	public static final int	LENGTH			= 73;
	public static final int	MAX_PRODUCTS	= 3;

	/** A fuel product purchased. */
	public static class Product
	{
		private String	productId;
		private String	literage;
		private String	amount;

		public Product()
		{
		}

		public Product(String productId, String literage, String amount)
		{
			this.productId = productId;
			this.literage = literage;
			this.amount = amount;
		}

		/** The product ID (positions 1 - 2) specifying the fuel product purchased. */
		public String getProductId()
		{
			return productId;
		}

		public void setProductId(String productId)
		{
			this.productId = productId;
		}

		/** The literage (positions 3 - 10) of the product purchased. */
		public String getLiterage()
		{
			return literage;
		}

		public void setLiterage(String literage)
		{
			this.literage = literage;
		}

		/** The amount (positions 11 - 22) of the product purchased. */
		public String getAmount()
		{
			return amount;
		}

		public void setAmount(String amount)
		{
			this.amount = amount;
		}
	}

	private String				vehicleUsage;
	private String				odometerReading;
	private final List<Product>	products	= new ArrayList<Product>();

	public ServiceStationData()
	{
	}

	public ServiceStationData(String data)
	{
		fromMsg(data);
	}

	public void fromMsg(String data)
	{
		this.vehicleUsage = FixedLayout.text(data, 0, 1);
		this.odometerReading = FixedLayout.text(data, 1, 6);
		this.products.clear();
		for (int i = 0; i < MAX_PRODUCTS; i++)
		{
			int start = 7 + i * 22;
			if (FixedLayout.text(data, start, 22).length() == 0)
				continue;
			products.add(new Product(FixedLayout.text(data, start, 2),
					FixedLayout.text(data, start + 2, 8), FixedLayout.text(
							data, start + 10, 12)));
		}
	}

	public String toMsg()
	{
		if (products.size() > MAX_PRODUCTS)
			throw new IllegalArgumentException("At most " + MAX_PRODUCTS
					+ " products are supported");
		StringBuilder sb = new StringBuilder();
		sb.append(FixedLayout.left("vehicleUsage", vehicleUsage, 1));
		sb.append(FixedLayout.left("odometerReading", odometerReading, 6));
		for (Product product : products)
		{
			sb.append(FixedLayout.left("productId", product.productId, 2));
			sb.append(FixedLayout.left("literage", product.literage, 8));
			sb.append(FixedLayout.left("amount", product.amount, 12));
		}
		return FixedLayout.left("serviceStationData", sb.toString(), LENGTH);
	}

	/** The vehicle usage (position 1): 0 - private, 1 - business. */
	public String getVehicleUsage()
	{
		return vehicleUsage;
	}

	public void setVehicleUsage(String vehicleUsage)
	{
		this.vehicleUsage = vehicleUsage;
	}

	/** The odometer reading (positions 2 - 7) of the vehicle. */
	public String getOdometerReading()
	{
		return odometerReading;
	}

	public void setOdometerReading(String odometerReading)
	{
		this.odometerReading = odometerReading;
	}

	/** The fuel products purchased, at most 3. */
	public List<Product> getProducts()
	{
		return products;
	}

	@Override
	public String toString()
	{
		return toMsg();
	}
}
