package exercicio06;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Quantos numeros serao cadastrados");
		int quantNumeros = sc.nextInt();

		while (quantNumeros <= 0) {
			System.out.println("Quantidade invalida, digite novamente.");
			System.out.println("Quantos numeros serao cadastrados");
			quantNumeros = sc.nextInt();
		}

		List<Integer> listaNumeros = new ArrayList<>();

		for (int i = 0; i < quantNumeros; i++) {
			System.out.println("Digite o numero:");
			int numero = sc.nextInt();
			listaNumeros.add(numero);
		}

		int maiorValor = 0;
		int numFrequente = 0;
		boolean empate = false;

		for (int i = 0; i < listaNumeros.size(); i++) {
			int contar = 0;

			for (int x = 0; x < listaNumeros.size(); x++) {
				if (listaNumeros.get(i).equals(listaNumeros.get(x))) {
					contar++;
				}
			}

			if (contar > maiorValor) {
				maiorValor = contar;
				numFrequente = listaNumeros.get(i);
				empate = false;
			}

			if (contar == maiorValor && listaNumeros.get(i) != numFrequente) {
				empate = true;
			}
		}

		if (empate == true) {
			System.out.println("Houve empate na maior frequencia!");
			System.out.println("Quantidade de ocorrencias: " + maiorValor);
		} else {
			System.out.println("Numero mais frequente: " + numFrequente);
			System.out.println("Quantidade de ocorrencias: " + maiorValor);
		}

		System.out.println("Lista cadastrada: " + listaNumeros);

		sc.close();
	}
}