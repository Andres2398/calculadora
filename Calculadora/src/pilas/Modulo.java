package pilas;

public class Modulo {
	Modulo anterior;

	int numero;

	public Modulo(int numero) {
		this.numero = numero;
	}

	public Modulo getAnterior() {
		return anterior;
	}

	public void setAnterior(Modulo anterior) {
		this.anterior = anterior;
	}


	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}
}
