package reaprendizado;
import java.util.Scanner;
public class E4 {
	public static double soma(double a, double b){
		return a + b;
	}
	public static double subtracao(double a, double b) {
		return a - b;
	}
	public static double mult(double a, double b) {
		return a * b;
	}
	public static double div(double a, double b) {
		return a / b;
	}
	
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int op;
	double a,b;
	double total =0;
	
	
	do {
	System.out.println("Escolha uma das opcoes a seguir: ");
	System.out.println("1 - Somar");
	System.out.println("2 - Subtrair");
	System.out.println("3 - Multiplicar");
	System.out.println("4 - Dividir");
	System.out.println("5 - Fechar");
	
	op = sc.nextInt();
	
	if(op >= 1 && op <= 4) {
		System.out.println("Digite o primeiro número: ");
		a = sc.nextDouble();
		
		System.out.println("Digite o segundo número: ");
		b = sc.nextDouble();
	
	switch(op) {
	case 1: 
		total = soma(a, b);
		break;
	case 2:
		total = subtracao(a, b);
		break;
	case 3:
		total = mult(a, b);
		break;
	case 4: 
		total = div(a, b);
		break;
	default:
		total =0; //
	}
	System.out.println("Resultado: " + total);
	}
	
	}while (op != 5);
	System.out.println("Saindo...");
	sc.close();
	
	
	}
}
