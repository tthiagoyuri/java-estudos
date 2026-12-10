
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class exercicio1 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Quantas alunos terao notas cadastradas?");
		int aluno = sc.nextInt();
		double media, nota, soma = 0;
		int aprovados = 0;

		List<Double> notasAlunos = new ArrayList<>();

		for (int i = 0; i < aluno; i++) {
			System.out.print("Nota do aluno" + (i + 1) + ":");
			nota = sc.nextDouble();
			while (nota < 0 || nota > 10) {
				System.out.println("Nota invalida, digite novamente!");
				System.out.print("Nota do aluno" + (i + 1) + ":");
				System.out.println();
				nota = sc.nextDouble();
			}
			notasAlunos.add(nota);
			soma = soma + nota;

			if (nota >= 7) {
				aprovados = aprovados + 1;
			}

		}

		media = soma / aluno;
		System.out.println("Quantidade de alunos: " + aluno);
		System.out.printf("Media geral de alunos %.2f ", media);
		System.out.println();
		System.out.println("Quantidade de alunos aprovados: " + aprovados);

		sc.close();
	}

}
