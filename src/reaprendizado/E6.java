package reaprendizado;
import java.util.Scanner;
public class E6 {
	public static void produtos() {
		
	}
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		int op;
	
		do {
		System.out.println("1 - Cadastrar produto");
		System.out.println("2 - Listar produtos");
		System.out.println("3 - Mostrar produto mais caro");
		System.out.println("4 - Mostrar valor total do estoque");
		System.out.println("5 - Sair");
		System.out.println("Escolha uma opção: ");
		
			switch(op) {
			case 1:
				System.out.println("Cadastrar");
				break;
			case 2:
				System.out.println("Listar");
				break;
			case 3: 
				System.out.println("Mostrar produto mais caro");
				break;
			case 4:
				System.out.println("Mostrar valor total do estoque");
				break;
			case 5:
				System.out.println("Saindo...");
				break;
			}
		
		
	}
}
