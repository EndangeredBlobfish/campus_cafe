package campus_cafe.model;

import java.math.BigDecimal;

public class Beverage extends Product {
	private BeverageSize beveragesize;
	
	public Beverage(String id, String name, BigDecimal basePrice) {
		super(id, name, basePrice);
		

	}
	
	public BigDecimal price() {
		return this.getBasePrice();
	}
	
	public void setBeverageSize(BeverageSize beverageSize) {
		this.beveragesize= beverageSize;
	}
	
	public BigDecimal prize() {
		BigDecimal price = this.getBasePrice().add(beverageSize.get Surcharge ());
		
		return price.multiply(BigDecimal.valueOf(this.getQuantity()));
		
		// return this.getBasePrice().multiply(BigDecimal value of(getQuantity()));
	}
}
