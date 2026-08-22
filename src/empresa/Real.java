package empresa;

public class Real extends Moeda{
	
	//Construtor da classe.
	public Real(double valor) {
		super(valor);
	}

	@Override
	//Método para aprensetar a informação da classe.
	public void info() {
		System.out.println("Real:" + this.valor);
		
	}
	
	@Override
	/* O método irá retornar o mesmo valor.
	 * O caso de converter não se aplica aqui, 
	 * pois só a classe dolar e euro serão convertidas para real.*/
	public double converter() {
		return this.valor;
	}

}