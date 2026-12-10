package exercicio08;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Quantos numeros serao cadastrados?");
		int quantNumeros = sc.nextInt();

		while (quantNumeros <= 0) {
			System.out.println("Quantidade invalida");
			System.out.println("Quantos numeros serao cadastrados?");
			quantNumeros = sc.nextInt();
		}

		List<Integer> listNumeros = new ArrayList<>();

		for (int i = 0; i < quantNumeros; i++) {
			System.out.println("Digite o numero:");
			int numero = sc.nextInt();
			listNumeros.add(numero);
		}

		System.out.println("Lista cadastrada: " + listNumeros);
		System.out.println("Numeros que aparecem apenas uma vez:");

		for (int i = 0; i < listNumeros.size(); i++) {

			int contar = 0;

			for (int x = 0; x < listNumeros.size(); x++) {

				if (listNumeros.get(i).equals(listNumeros.get(x))) {
					contar++;
				}
			}

			if (contar == 1) {
				System.out.println(listNumeros.get(i));
			}
		}

		sc.close();
	}
}