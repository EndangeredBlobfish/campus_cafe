package campus_cafe.model;

import java.math.BigDecimal;


public class Extra {
	private String name;
	private BigDecimal price;
	
	public Extra(String name, BigDecimal price) {
		this.name = name;
		this.price = price;
		
	}
	
	public String getName() {
		return name;
	}
	
	public BigDecimal getPrice() {
		return price;
	}
	
	

}
