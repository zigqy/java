package reaprendizado;
import java.util.Scanner;
public class E6 {
	static class Produto{
		String nome;
		double preco;
		int quantidade;
	}
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	Produto[] produtos = new Produto[100];
	int totalProdutos =0;
	int op;
	
		do {
		System.out.println("1 - Cadastrar produto");
		System.out.println("2 - Listar produtos");
		System.out.println("3 - Mostrar produto mais caro");
		System.out.println("4 - Mostrar valor total do estoque");
		System.out.println("5 - Sair");
		System.out.println("Escolha uma opção: ");
		op =sc.nextInt();
		sc.nextLine();
		
			switch(op) {
			case 1:
				if(totalProdutos<100) {
					produtos[totalProdutos] = new Produto();
					
					System.out.println("Nome: ");
					produtos[totalProdutos].nome = sc.nextLine();
					
					System.out.println("Preço: ");
					produtos[totalProdutos].preco = sc.nextDouble();
					
					System.out.println("Quantidade: ");
					produtos[totalProdutos].quantidade = sc.nextInt();
					sc.nextLine();
					
					totalProdutos++;
					System.out.println("Produto Cadastrado!");
					}else {
						System.out.println("Limite de produtos atingido!");
					}
				break;
			case 2:
				for(int i = 0; i<totalProdutos; i++){
				System.out.println("\nProduto " + (i+1));	
				System.out.println("Nome: " + produtos[i].nome);
				System.out.println("Preço: " + produtos[i].preco);
				System.out.println("Quantidade: " + produtos[i].quantidade);
				}
				break;
			
			case 3: 
				if(totalProdutos>0) {
					Produto maisCaro = produtos[0];
					
					for (int i=0;i<totalProdutos;i++) {
						if(produtos[i].preco > maisCaro.preco) {
							maisCaro = produtos[i];
						}
					}
					System.out.println("\nProduto mais caro:");
					System.out.println("Nome: " + maisCaro.nome);
					System.out.println("Preço: " + maisCaro.preco);
				}else {
					System.out.println("Nenhum produto cadastrado!");
				}
				break;
			case 4:
				double totalEstoque =0;
					
					for(int i=0;i<totalProdutos;i++) {
						totalEstoque += produtos[i].preco * produtos[i].quantidade;
					}
					System.out.println("Valor total do estoque: " + totalEstoque);
				break;
				
			case 5:
				System.out.println("Saindo...");
				break;
			
			default:
				System.out.println("Opção inválida!");
			}
	}while(op !=5);
	sc.close();
}
}
