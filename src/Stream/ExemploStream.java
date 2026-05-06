package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExemploStream {

	public static void main(String[] args) {

		List<String> estados = Arrays.asList("São Paulo", "Rio de Janeiro", "Minas Gerais", "Espirito Santo",
				"São Paulo", "Rio de Janeiro", "Minas Gerais", "São Paulo", "Rio de Janeiro");

		List<String> estadosEmMaiusculo = estados.stream()
				.map(x -> x.toUpperCase())
				.collect(Collectors.toList());

		List<String> estadosUnicos = estados.stream()
				.distinct()
				.collect(Collectors.toList());
		
		Long quantidadeDeEstados = estados.stream()
				.distinct()
				.count();
		
		System.out.println("Estados em maiúsculo: " + estadosEmMaiusculo);
		System.out.println("\nEstados únicos: " + estadosUnicos);
		System.out.println("\nQuantidade de estados únicos: " + quantidadeDeEstados);
		
		System.out.println("\nColeção/Dados Inicial: " + estados);
	}
}