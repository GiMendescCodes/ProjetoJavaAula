package poo;

public class TestaCarro {

	public static void main(String[] args) {
		
		// Instanciamento | Instanciar um objeto
		Carro c1 = new Carro("kombi", 4, 4, "XYZ");	// c1 é um objeto
		Carro c2 = new Carro("Toyta",2, 4, "Supra");
		
//		c1.Marca = "Kombi";
//		c1.portas = 4;
		
//		c1.setMarca("kombi");
//		c1.setPortas(4);
		
		c1.locomover();
		
		System.out.println("Marca: " + c1.getMarca());
		System.out.println("Qtd. Portas: " + c1.getPortas());
		System.out.println(c1.parar());
		
		System.out.println(" ");
		
		System.out.println("Marca: " + c2.getMarca());
		System.out.println("Qtd. Portas: " + c2.getPortas());
	}

}