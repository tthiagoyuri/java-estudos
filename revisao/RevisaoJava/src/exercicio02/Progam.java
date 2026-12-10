package exercicio02;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Progam {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Quantos produtos serao cadastrados?");
		int quantProdutos = sc.nextInt();

		List<String> nomes = new ArrayList<>();
		List<Integer> quantProduto = new ArrayList<>();
		List<Double> valorProduto = new ArrayList<>();

		String nome;
		double preço = 0, totalEstoque = 0;
		int quantidade = 0, quantEstoque = 0;
		sc.nextLine();
		for (int i = 0; i < quantProdutos; i++) {
			System.out.println("Produto : " + (i + 1));
			System.out.print("Nome: ");
			nome = sc.nextLine();

			System.out.print("Preço: ");
			preço = sc.nextInt();
			while (preço < 0) {
				System.out.print("Preço invalido");
				System.out.print("Preço: ");
				preço = sc.nextInt();
			}

			System.out.print("Quantidade: ");
			quantidade = sc.nextInt();
			sc.nextLine();
			while (quantidade < 0) {
				System.out.print("Quantidade invalida");
				System.out.print("Quantidade: ");
				quantidade = sc.nextInt();
				sc.nextLine();
			}
			if (quantidade < 5) {
				quantEstoque++;
			}
			totalEstoque = totalEstoque + (preço * quantidade);

			nomes.add(nome);
			quantProduto.add(quantidade);
			valorProduto.add(preço);

		}

		System.out.println("Quantidade de produtos: " + quantProdutos);
		System.out.printf("Valor total do estoque: R$ %.2f%n", totalEstoque);
		
		
		System.out.println("Produtos com estoque baixo: " + quantEstoque);

		sc.close();

	}

}
