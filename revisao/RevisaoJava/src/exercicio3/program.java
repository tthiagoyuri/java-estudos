package exercicio3;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		int vendasAcima=0;
		double faturamento = 0;
		double maiorVenda = 0;
		double valorVenda = 0;
		List<String> nomes = new ArrayList<>();
		List<Double> preçoUnitario = new ArrayList<>();
		List<Integer> quantVendas = new ArrayList<>();
		

		System.out.print("Quantas vendas serao cadastra: ");
		int vendasCadastradas = sc.nextInt();

		while (vendasCadastradas <= 0) {
			System.out.println("Quantidade invalida, digite novamente!");
			System.out.print("Quantas vendas serao cadastra: ");
			vendasCadastradas = sc.nextInt();
			
		}
		sc.nextLine();

		for (int i = 0; i < vendasCadastradas; i++) {

			System.out.println("Produto" + (i + 1) + ":");
			System.out.print("Nome");
			String nome = sc.nextLine();

			System.out.print("Preço unitario:");
			double preço = sc.nextDouble();
			while (preço <= 0) {
				System.out.println("Preço invalido, digite novamente!");
				System.out.print("Preço unitario: ");
				preço = sc.nextDouble();
			}

			System.out.print("Quantidade: ");
			int quantidade = sc.nextInt();
			while (quantidade <= 0) {
				System.out.println("Quantidade invalida, digite novamente!");
				System.out.print("Quantiadade: ");
				quantidade = sc.nextInt();

			}
			sc.nextLine();
			valorVenda = preço * quantidade;

			if (valorVenda > 200) {
				vendasAcima++; 
			}
			if (valorVenda > maiorVenda) {
				maiorVenda = valorVenda;
			}
			nomes.add(nome);
			preçoUnitario.add(preço);
			quantVendas.add(quantidade);
			faturamento = faturamento + (preço * quantidade);
		}

		System.out.println("Quantidade de vendas: " + vendasCadastradas);
		System.out.printf("Faturamento total %.2f%n", faturamento);
		System.out.println("Vendas acima de R$200.00: " + vendasAcima);
		System.out.printf("Maior valor de venda: R$ %.2f%n", maiorVenda);

		sc.close();
	}

}
