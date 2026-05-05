package pooPolimorfismo;

public class TriAtleta extends Pessoa implements Iciclista {// implements adicionar/metodos

	int competicoes;

	public TriAtleta(String nome, int idade, int competicoes) {
		super(nome, idade);
		this.competicoes = competicoes;
	}

	public int getCompeticoes() {
		return competicoes;
	}

	public void setCompeticoes(int competicoes) {
		this.competicoes = competicoes;
	}

	public void competicoesConcluidas() {
		System.out.println("Competições concluidas" + this.competicoes);
	}

	public void competicoesConcluidas(int numero) {
		System.out.println("Competições conluidas:" + numero);
	}

	// polimosrfismo de sobrescrita
	public void visualizar() {
		super.visualizar();
		System.out.println("Competições: " + this.competicoes);
	}

	// metodos implementados das interfaces
	public void pedalar() {
		System.out.println("Estou pedalando..");
	}

	@Override //anotação - etique - indica que o metodo esta sendo sobreescrito um metodo existente
	public String aquecer(){
		return "Estou aquecendo...";
	}
}
