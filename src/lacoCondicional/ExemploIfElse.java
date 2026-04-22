package lacoCondicional;

import java.util.Scanner;

public class ExemploIfElse {

	public static void main(String[] args) {
		
		float nota1, nota2, media;
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite a primeira nota: ");
		nota1 = leia.nextFloat();
		
		System.out.println("Digite a segunda nota: ");
		nota2 = leia.nextFloat();
		
		media = (nota1 + nota2) / 2;
		
		if(media >= 7) {
			System.out.println("Média: " + media + " Parabéns, pessoa participante aprovada.");
		}else {
			System.out.println("Média: " + media + " Infelizmente, a pessoa participante foi reprovada.");
		}

	}

}
