package h1;

public class H1_main {
	public static void main(String[] args) {

		int zone = 6;
		double price = 2.0;
		
		switch (zone) {
		
		case 1:
			price = price;
		System.out.println("Zone 1: " + price);	
		break;
			
		case 2:
			price = 2.35;
			System.out.println("Zone 2: " + price);
			break;
			
		case 3:
		case 4:
			price = 2.85;
			System.out.println("Zone 3 und 4: " + price);
			break;
			
		case 5:
			price = 3.55;
			System.out.println("Zone 5: " + price);
			break;
		
			default: 
			price = 4.0;
			System.out.println("ab Zone 6: " + price);
			break;
		
			
		}
	}
}
