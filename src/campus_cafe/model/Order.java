package campus_cafe.model;

import java.math.BigDecimal;
import java.util.*;

public class Order {
	List<LineItem> lineItems = new ArrayList<>();
	
		public Order () {
			
	}
	
	public void addLineItem(String name, int quantity, BigDecimal cost) {
		LineItem item = new LineItem(name, quantity, cost);
		
		lineItems.add(item);
	}
	
// Overload Method
	public void addLineItem(Product product) {
		addLineItem(product.getName(), product.getQuantity(), product.price());
	}
	
	public BigDecimal calculateSalesTax() {
		BigDecimal salesTax = BigDecimal.valueOf(0);
		
		for(LineItem lineItem: lineItems) {
			salesTax = salesTax.add(lineItem.getCost()
					.multiply(BigDecimal.valueOf(.085)));	
		}
		
		return salesTax;
	}
	
	public BigDecimal calculateTotalOrder() {
		BigDecimal grandTotal = BigDecimal.valueOf(0);
		
		for(LineItem lineItem: lineItems) {
			grandTotal = grandTotal.add(lineItem.getCost());	
		}
		
		grandTotal = grandTotal.add(calculateSalesTax());
		
		return grandTotal;
	}
	
	
	
	public List<String> getFormattedLineItems() {
		List<String> formattedItems = new ArrayList<>();
		
		for(LineItem lineItem: lineItems) {
			String newItem = String.format("(%d) %s -- $%.2f", 
					lineItem.getQuantity(), lineItem.getName(), lineItem.getCost());
			
			formattedItems.add(newItem);
		}
		
		return formattedItems;
		
	}
				
}
	
	
	
	