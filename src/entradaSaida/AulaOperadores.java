package entradaSaida;

import java.util.Scanner;

public class AulaOperadores {

	public static void main(String[] args) {
		
		//Variaveis
		float celcius, fanhreit;
		Scanner leia = new Scanner(System.in);
		
		//Entrada de dados
		System.out.println("Insira a temperatura em Celcius: ");
		celcius = leia.nextFloat();
		
		//Processamento
		fanhreit = celcius * 1.8f + 32;
		
		//Saída
		System.out.println("A temperatura em fanhreit é: " + fanhreit);
		
		

	}

}
