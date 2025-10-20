package pilas;

public class Cabecera {
	Modulo ultimo;
	int tamano;
	
	
	public Cabecera(Modulo cabecera) {
		
		this.ultimo = cabecera;
	}
	public Modulo getUltimo() {
		return ultimo;
	}
	public void setUltimo(Modulo cabecera) {
		this.ultimo = cabecera;
	}
	public int getTamano() {
		return tamano;
	}
	public void setTamano(int tamano) {
		this.tamano = tamano;
	}

}
