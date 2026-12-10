package exercicio10;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Progam {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Quantos numeros serao cadastrados?");
		int quantNumeros = sc.nextInt();

		while (quantNumeros <= 0) {
			System.out.println("Quantidade invalida");
			System.out.println("Quantos numero serao cadastrados?");
			quantNumeros = sc.nextInt();
		}

		List<Integer> listNumeros = new ArrayList<>();
		List<Integer> listaInversa = new ArrayList<>();

		for (int i = 0; i < quantNumeros; i++) {
			System.out.println("Digite o numero.");
			int numero = sc.nextInt();
			listNumeros.add(numero);
		}
		for (int i = (listNumeros.size() - 1); i >= 0; i--) {
			listaInversa.add(listNumeros.get(i));

		}

		System.out.println("Lista original!" + listNumeros);
		System.out.println("Lista inversa!" + listaInversa);

		sc.close();
	}
}
