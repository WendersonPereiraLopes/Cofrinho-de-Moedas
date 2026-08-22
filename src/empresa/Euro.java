package empresa;

public class Euro extends Moeda {
	
	//Construtor da classe.
	public Euro(double valor) {
		super(valor);
	}

	@Override
	//Método para aprensetar a informação da classe.
	public void info() {
		System.out.println("Euro: " + this.valor);
	}

	@Override
	//Para taxa de conversão do método utilizei a cotação do dia 20/08/26.
	public double converter() {
		return 6.07 * this.valor;	
	}
}