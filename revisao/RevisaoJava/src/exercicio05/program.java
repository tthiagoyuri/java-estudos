package exercicio05;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Quantos numeros serao cadastrados?");
		int quantNumeros = sc.nextInt();
		while (quantNumeros <= 0) {
			System.out.println("Valor invalido, digite novaente!");
			System.out.println("Quantos numeros serao cadastrados?");
			quantNumeros = sc.nextInt();
		}

		List<Integer> listNumeros = new ArrayList<>();

		for (int i = 0; i < quantNumeros; i++) {
			System.out.println("Digite o numero!");
			int numero = sc.nextInt();

			listNumeros.add(numero);

		}

		int maiorNumero;
		maiorNumero = listNumeros.get(0);

		for (int i = 0; i < listNumeros.size(); i++) {
			if (maiorNumero < listNumeros.get(i)) {
				maiorNumero = listNumeros.get(i);
			}

		}
		int segundoMaior;
		segundoMaior = listNumeros.get(0);
		boolean achou = false;
		for (int i = 0; i < listNumeros.size(); i++) {
			if (maiorNumero > listNumeros.get(i)) {
				if (achou == false) {
					segundoMaior = listNumeros.get(i);
					achou = true;
				} else {
					if (segundoMaior < listNumeros.get(i)) {
						segundoMaior = listNumeros.get(i);
					}

				}
			}
		}
		if (achou == true) {
			System.out.println(segundoMaior);

		} else {
			System.out.println("Não existe segundo maior distinto.");
		}

		System.out.println("Lista cadastrada" + listNumeros);
		sc.close();
	}

}
