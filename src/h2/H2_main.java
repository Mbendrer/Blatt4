package h2;

public class H2_main {
	public static void main(String[] args) {

		
		boolean x;
		boolean y;
		boolean a;
		boolean b;
		boolean c = false;
		int input = 10;
		
		
		switch (input) {
		case 10:
		case 11:
			x = true;
			break;
			default: 
			x = false;
		}
		
		
		switch (input) {
		case 11:
		case 1:
			y = true;
			break;
			default:
			y = false;
		}
		
		
		if (x == true && y == true) {
			a = true;
			c = false;
			} else {
				a = false;
			}
		
			
		
		if (x == true || x != y) {
			b = true;
			} else {
				b = false;
			}
	
		
		if ((x == true && y == false)  || (x == false && y == false)) {
			c = true;	
			
		}
		
		if (x == false && y == true) {
			c = false;
		
		}
		
		System.out.println("x: " + x);
		System.out.println("y: " + y);
		System.out.println("a: " + a);
		System.out.println("b: " + b);
		System.out.println("c: " + c);
		
		
		
	}
}



	
