package exercicio07;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("quantos numeros serao cadastrados?");
		int quantNumeros = sc.nextInt();
		while (quantNumeros <= 0) {
			System.out.println("Quantidade invalida, digite novamente");
			System.out.println("quantos numeros serao cadastrados?");
			quantNumeros = sc.nextInt();
		}

		List<Integer> listaNumeros = new ArrayList<>();

		for (int i = 0; i < quantNumeros; i++) {
			System.out.println("Digite o numero desejado.");
			int numero = sc.nextInt();

			listaNumeros.add(numero);
		}

		for (int i = 0; i < listaNumeros.size(); i++) {
			int contador = 0;
			for (int x = 0; x < listaNumeros.size(); x++) {
				if (listaNumeros.get(i).equals(listaNumeros.get(x))) {
					contador++;
				}
			}

			System.out.println(listaNumeros.get(i));
			System.out.println(contador);
		}

		sc.close();
	}

}
