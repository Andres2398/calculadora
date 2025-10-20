package pilas;

import java.util.Scanner;

public class Pila {
	Cabecera cabecera;
	int tamano;
	
	
	public int getTamano() {
		return tamano;
	}

	

	public void añadir(int elemento) {
		Modulo m = new Modulo(elemento);
		if (cabecera == null)
			cabecera = new Cabecera(m);
		else
			cabecera.getUltimo().setAnterior(m);
		tamano++;
	}

	public int quitar() {
		int ultimo = cabecera.getUltimo().getNumero();
		if (cabecera.getUltimo().getAnterior() == null) {
			cabecera = null;
		}
		else
			cabecera.setUltimo(cabecera.getUltimo().getAnterior());
		tamano--;
		return ultimo;
	}

	public int mostrarUltimo() {
		return cabecera.getUltimo().getNumero();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("Introduce el siguiente elemento");

		}
	}
}
