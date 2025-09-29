package campus_cafe;

import campus_cafe.data.*;
import campus_cafe.model.*;

import java.util.*;

public class Main {
	private static Scanner sc = new.Scanner(System.in)
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Order order = new Order
		//Order order = 
		//while is pretest loop
		Menu menu = new Menu();
		String menuOption = getMenuOption(menu); // Seeding loop
		while (!menuOption.equalsIgnoreCase("end")) {
		//	Product item = menu.
			//smth
			
		}
			
	
			
			//menu.displayMenu();
			//System.out.print("\nPlease make selection: ");
			//String menuOption = sc.nextLine();
			//Product item = menu.getMenuItem(menuOption);
			if(item == null) {
			System.out.println("Your selection is invalid");
			continue;
		}
		
		//Get the quantity from the user.
		System.out.print("Quantity: ");
		int quantity = sc.nextInt();
		sc.nextLine():
			
		item.setQuantity(quantity)
			
		if (item instanceof Beverage) {
			BeverageSize beverageSize = getBeverageSize();
			((Beverage item.setBeverages))
		
			}
		
		//this is first method order.addLineItem(item.getName(), quantity, item.getBasePrice());
		order.addLineItem(item);
		
		System.out.println(String.format("\nYou selected: %s -- %s -- %.2f",
					item.getId(), item.getName(), item.equals(getBasePrice(), item.price())));
		
		
		} while(!menuOption.equals("end"));
		
		//menuOption execute
		//sizes or whatnot
		
		List<String> lineItems = order.getFormattedLineItems();
		for(String lineItem : lineItems) {
			System.out.println(lineItem);
	}
	
	private static String  getMenuOption(Menu, menu) {
		menu.displayMenu();
		System.out.print("\nPlease make selection: ");
		
	}
}
