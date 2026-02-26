package reaprendizado;

public class E2 {

	public static void main(String[] args) {
	
		String product1 = "Computer";
		String product2 = "Office desk";
		
		int age = 20;
		int code = 5290;
		char gender = 'F';
		
		double price1 = 2100.0;
		double price2 = 650;
		double measure = 52.234567;
		
		System.out.println("Products: ");
		System.out.println(product1 +", wich price is $ 2100.0  ");
		System.out.println(product2 +", wich price is $ 650.50" );
		System.out.println();
		System.out.println("Record: " + age + " years old, code " + code + " and gender: " + gender);
		System.out.println();
		System.out.printf("Measure with eight decimal places: %.8f%n", measure);
		System.out.printf("Rouded (three decimal places): %.3f%n", measure);
		

	}

}
