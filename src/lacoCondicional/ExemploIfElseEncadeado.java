package lacoCondicional;

import java.util.Scanner;

public class ExemploIfElseEncadeado {

	public static void main(String[] args) {
		float nota1, nota2, media;
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite a primeira nota: ");
		nota1 = leia.nextFloat();
		
		System.out.println("Digite a segunda nota: ");
		nota2 = leia.nextFloat();
		
		media = (nota1 + nota2) / 2;
		
		if(media >= 7) {
			System.out.println("Média: " + media + " \nParabéns, pessoa participante aprovada.");
		}
		else if(media >=5) {
			System.out.println("Média: " + media + "\nInfelizmente, a pessoa não atingiu a média e fará o exame para nova tentativa.");
		}
		else {
			System.out.println("Média: " + media + " \nInfelizmente, a pessoa participante foi reprovada.");
		}

	}

}
