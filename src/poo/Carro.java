package poo;

// A classe é o Molde
public class Carro {

	// Atributos
	private String marca;
	private int rodas;
	private int portas;
	private String modelo_motor;
	
	//Método contrutor
	public Carro(String marca, int rodas, int portas, String modelo_motor) {
		this.marca = marca;
		this.rodas = rodas;
		this.portas = portas;
		this.modelo_motor = modelo_motor;
	}

	// Métodos de acesso/especiais - (Get/Set)
	// Get -> acessa metodo e mostra metodo para usuário(apresents)
	// Set -> acessa metodo e o usuario consegue "colocar" dado no metodo e faz uma(define)
	// validação
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;// this é a froma que o codigo entende quem é o parametro quem é o atributo(ou
							// seja atributo = marca/ parametro = kombi)
	}

	public int getRodas() {
		return rodas;
	}

	public void setRodas(int rodas) {
		this.rodas = rodas;
	}

	public int getPortas() {
		return portas;
	}

	public void setPortas(int portas) {
		this.portas = portas;
	}

	public String getModelo_motor() {
		return modelo_motor;
	}

	public void setModelo_motor(String modelo_motor) {
		this.modelo_motor = modelo_motor;
	}

	// Métodos
	public void locomover() {
		System.out.println("Estou me locomovendo...");
	}

	public String parar() {
		return "Estou parando";
	}

}