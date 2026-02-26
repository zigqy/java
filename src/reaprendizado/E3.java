package reaprendizado;
import java.util.Scanner;
public class E3 {

	public static double soma(double x, double y){		
		return x + y;
		
	}
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	double x, y; 
	double total;
	System.out.println("Insira dois valores para fazermos a soma: ");
	x = sc.nextDouble();
	y = sc.nextDouble();
	
	total = soma(x, y);
	
	System.out.printf("Resultado: %.2f%n" , total);
	

	}

}
