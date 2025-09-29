package campus_cafe.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;




public class Food extends Product {
	private List<Extra> extras = new ArrayList<>();
	
	
	public Food(String id, String name, BigDecimal basePrice) {
		
		super(id, name, basePrice);
	}
	
	
	public void addExtra(Extra extra) {
		extras.add(extra);
	}
	
	public BigDecimal price() {
		BigDecimal total = getBasePrice();
		
		
		for (Extra extra : extras) {
			total = total.add(extra.getPrice());
		}
		
		return total.multiply(BigDecimal.valueOf(getQuantity()));
	}
	
	public List<Extra> getExtras() {
		return extras;
	}
}
