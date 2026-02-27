package reaprendizado;
import java.util.Scanner;
public class E5 {

	public static void Alunos() {
		String[] aluno = new String[5];
		double[] medias = new double[5];
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0; i<5; i++) {
			System.out.println("Informe o nome do aluno: ");
			aluno[i] = sc.nextLine();
			
			
			System.out.println("Informe a primeira nota: ");
			double nota1 = sc.nextDouble();
			System.out.println("Informe a segunda nota: ");
			double nota2 = sc.nextDouble();
			
			sc.nextLine(); // só pra limpar buffer
			
			medias[i] = (nota1 + nota2) / 2;
			
			
		}

		
		double maior = medias[0];
		int indMaior = 0;
		double menor = medias[0];
		int indMenor =0;
		
		for(int j=1;j<5;j++) {
			if(medias[j] > maior) {
				maior = medias[j];
				indMaior = j;
			}if(medias[j] < menor) {
				menor = medias[j];
				indMenor = j;
			}
			
		}
		
		System.out.println("\n --------RESULTADOS-------- \n");
		
		for(int i=0;i<5;i++) {
			System.out.println("Aluno: " + aluno[i]);
			System.out.println("Média: " + medias[i]);
			
			if(medias[i] >= 7) {
				System.out.println("Aprovado!\n");
			}else {
				System.out.println("Reprovado!\n");
			}
			System.out.println("\n--------Estatisticas da Turma--------\n");
			System.out.println("Maior média: " + maior);
			System.out.println("Aluno com maior média: " + aluno[indMaior]);
			System.out.println("Menor média: " + menor);
			System.out.println("Aluno com menor média: " + aluno[indMenor]);
		}
		sc.close();
	}
	public static void main(String[] args) {
		Alunos();
	}

}
