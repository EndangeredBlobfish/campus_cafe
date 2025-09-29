package campus_cafe.model;

import java.util
import java.math.BigDecimal;*;

public class Order {
	List<LineItem> lineItems = new ArrayList<>();
	
}
	public Order () {
		

	}
	//only need 1 addLineItem method), greater functionality
	//public void addLineItem(String name, int quantity, BigDecimal cost) {
		//LineItem item = new LineItem(name, quantity, cost);
		
		//lineItems.add(item);
		
	
	// Add the calculated sales tax for this item to the class's salesTax field.
	}
	

	public void addLineItem(Product product) {
		addLineItem(product.getName(), product.getQuantity(), product.getBasePrice());
		
	
	}
	
	public BigDecimal getSalesTax() {
		return this.salesTax;
		
	}
	
	public BigDecimal calculateSalesTax() {
		BigDecimal salesTax = BigDecimal.valueOf(0);
		
		for(Lineitem lineItem: lineItems) {
			salesTax = salesTax.add(lineItem.getCost()
					.multiply(BigDecimal.valueOf(.085)
							.multiply(BigDecimal.valueOf(.getQuantity())));
			//.085 is the sales tax
		}
		
		return salesTax;
	}
	
	
	
	public List<Strings> getFormattedLineItems() {
		List<String> formattedItems = new ArrayList<>();
		
		for(LineItem lineItem: lineItems) {
			String newItem = String.format("(%d) %s -- $%.2f", 
					lineItem.getQuantity() lineItem.getName(), lineItem.getCost());
		}
		
		//"%s" is the first parameter, %.2f next paramater
		return formattedItems;
		
	}
				
}
	
	
	
	