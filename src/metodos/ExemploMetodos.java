package metodos;

public class ExemploMetodos {

	public static void main(String[] args) {
		
		int resultado = somar(2,5);//resulado númerico
		
		System.out.println("O primeiro resultado: " + resultado);
		
		mensagem();
		
	}

	// para declarar metodos escrever ele fora da estrtutura do public static, ja
	// que essa estrtura é para executar

	public static int somar(int num1, int num2) { // assinatura do método(tipo, indepedente, procedimento)
		return num1 + num2;
	}
	public static void mensagem() {
		System.out.println("Esse método não tem retorno (void)");
	}
}
