package exercicio04;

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
			System.out.println("Quantodade invalidade. Digite novamente.");
			System.out.println("Quantos numeros serao cadastrados?");
			quantNumeros = sc.nextInt();
		}
		List<Integer> primeiraLista = new ArrayList<>();
		List<Integer> segundaLista = new ArrayList<>();
		List<Integer> listaDeIguais = new ArrayList<>();

		for (int i = 0; i < quantNumeros; i++) {
			System.out.println("Digite o numero");
			int num = sc.nextInt();
			primeiraLista.add(num);
		}
		for (int z = 0; z < quantNumeros; z++) {
			System.out.println("Digite o numero");
			int num = sc.nextInt();
			segundaLista.add(num);
		}
		for (int x = 0; x < primeiraLista.size(); x++) {
			for (int y = 0; y < segundaLista.size(); y++) {

				if (primeiraLista.get(x).equals(segundaLista.get(y))) {
					boolean achou = false;
					for (int p = 0; p < listaDeIguais.size(); p++) {
						if (primeiraLista.get(x).equals(listaDeIguais.get(p))) {
							achou = true;
						}
					}
					if (achou == true) {
					} else {
						listaDeIguais.add(primeiraLista.get(x));
					}

				}
			}
		}
		System.out.println("Listacom os numeros iguais: " + listaDeIguais);
		sc.close();
	}

}
