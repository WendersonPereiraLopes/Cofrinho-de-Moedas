package empresa;

import java.util.Objects;

public abstract class Moeda {
	
	// Atributo
	double valor;
	
	@Override
	// utilizei o hasCode para dar uma valor em hash ao objeto. 
	public int hashCode() {
		return Objects.hash(Double.valueOf(valor));
	}

	@Override
	// utilizei o equals para comparar valores de objetos.
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Moeda other = (Moeda) obj;
		return Double.doubleToLongBits(valor) == Double.doubleToLongBits(other.valor);
	}
	
	// Contrutor da classe
	public Moeda(double valor) {
		this.valor = valor;
	}
	
	// Assinatura de dois métodos abstratos
	public abstract void info();
	public abstract double converter();
}
