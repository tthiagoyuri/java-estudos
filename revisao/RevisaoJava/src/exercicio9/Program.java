package exercicio9;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Quantos numeros serao digitados?");
		int quantNumeros = sc.nextInt();

		while (quantNumeros <= 0) {
			System.out.println("Quantidade invalida");
			System.out.println("Quantos numeros serao cadastrados?");
			quantNumeros = sc.nextInt();
		}

		List<Integer> listaNumeros = new ArrayList<>();
		List<Integer> numerosPar = new ArrayList<>();
		List<Integer> numerosImpar = new ArrayList<>();

		for (int i = 0; i < quantNumeros; i++) {
			System.out.println("Digite o numero desejavel.");
			int numeros = sc.nextInt();
			listaNumeros.add(numeros);
		}
		for (int i = 0; i < listaNumeros.size(); i++) {
			if (listaNumeros.get(i) % 2 == 0)
				numerosPar.add(listaNumeros.get(i));

			else {
				numerosImpar.add(listaNumeros.get(i));

			}
		}

		System.out.println("Lista original." + listaNumeros);
		System.out.println("Lista numeros pares." + numerosPar);
		System.out.println("Lista numeros impares." + numerosImpar);
		sc.close();
	}
}