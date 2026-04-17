package entradaSaida;

import java.util.Scanner;

public class AulaScanner {

	public static void main(String[] args) {
	
		
		//Declarando as variaveis
		Scanner leia = new Scanner(System.in);
		String nome;
		
		//Entrada de dados
		System.out.println("Digite o seu nome: ");
		
		//Processamento
		nome = leia.nextLine();
		
		//Saída de dados
		System.out.println("Bom dia, " + nome);

	}

}
