package empresa;

import java.util.ArrayList;

public class Cofrinho {
	
	//Utilização do ArrayList para fazer coleção de moedas
	private ArrayList<Moeda>listaMoedas = new ArrayList<Moeda>();
	
	//método de adicionar moedas
	public void adicionar(Moeda moeda) {
		listaMoedas.add(moeda);
	}
	
	// método de remover moedas
	public void remover(Moeda moeda) {
		if(listaMoedas.remove(moeda)) {
			System.out.println("\nMoeda removida com sucesso!\n");
		}
		else {
			System.out.println("\nA moeda que tentou remover precisa ser do mesmo valor!\n");
		}
		
	}
	
	// método de listar as moedas dentro da coleção.
	public void listagemMoedas() {
		// utilizei for-each para percorrer a lista de moedas existentes. 
		for(Moeda moeda : listaMoedas) {
			moeda.info();
		}
	}
	
	//método de retonar o total de moedas convertidas. 
	public void totalConvertido() {
		double total = 0;
		
		for(Moeda moeda : listaMoedas) {
			total += moeda.converter();
		}
		
		System.out.printf("\nTotal de Moedas: R$ %.2f\n", total);
	}

}
