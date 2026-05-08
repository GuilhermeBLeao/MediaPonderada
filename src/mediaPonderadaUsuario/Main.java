package mediaPonderadaUsuario;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double nota1, nota2, nota3, mediaPonderada;
		int peso1, peso2, peso3;
		System.out.println("Por favor, digite a primeira nota do aluno: ");
		nota1 = sc.nextDouble();
		System.out.println("Por favor, digite a segunda nota do aluno: ");
		nota2 = sc.nextDouble();
		System.out.println("Por favor, digite a terceira nota do aluno: ");
		nota3 = sc.nextDouble();
		System.out.println("Por favor, digite o peso para a primeira nota: ");
		peso1 = sc.nextInt();
		System.out.println("Por favor, digite o peso para a segunda nota: ");
		peso2 = sc.nextInt();
		System.out.println("Por favor, digite o peso para a terceira nota: ");
		peso3 = sc.nextInt();
				
		mediaPonderada = (nota1 * peso1 + nota2 * peso2 + nota3 * peso3) / (peso1 + peso2 + peso3);
		
		System.out.println("A media ponderada dos valores digitados = " + mediaPonderada);
		mediaPonderada = Math.round(mediaPonderada);
		System.out.println("A media ponderada arredondada dos valores digitados = " + mediaPonderada);
		
		if(mediaPonderada >= 7.0)
			System.out.println("Aprovado");
		else if(mediaPonderada >= 5.0 )
			System.out.println("Recuperacao");
		else
			System.out.println("Reprovado");
		
		sc.close();
	}
}
