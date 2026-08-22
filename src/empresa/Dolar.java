package empresa;

public class Dolar extends Moeda{
	
	//Construtor da classe.
	public Dolar(double valor) {
		super(valor);
	}

	@Override
	//Método para aprensetar a informação da classe.
	public void info() {
		System.out.println("\nDolar: " + this.valor);
	}

	@Override
	//Para taxa de conversão do método utilizei a cotação do dia 20/08/26.
	public double converter() {
		return 5.19 * this.valor;
	}

}
