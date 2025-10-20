package calculadora;

import java.util.Scanner;

import pilas.Pila;

public class Calculadora {
	Pila pila;

	public Calculadora() {
		pila = new Pila();
	}

	public void dividirCadena(String cadena) {
		String digito = "";
		for (int i = 0; i < cadena.length(); i++) {
			if (cadena.charAt(i) != ' ')
				digito += cadena.charAt(i);
			else {
				comprobarDigito(digito);
				digito = "";
			}
		}
	}

	private void comprobarDigito(String digito) {

		try {
			int numero = Integer.parseInt(digito);
			pila.añadir(numero);
		} catch (Exception e) {
			if (digito.equals("*"))
				multiplicar();
			else if (digito.equals("+"))
				sumar();
			else if (digito.equals("-"))
				restar();
			else if (digito.equals("/"))
				dividir();
		}
	}

	private void dividir() {
		int a;
		int b;
		if (pila.getTamano() < 2)
			System.out.println("No hay suficientes numeros para hacer operaciones");
		else {
			b = pila.quitar();
			a = pila.quitar();

		}
			
	}

	private void restar() {
		// TODO Auto-generated method stub

	}

	private void sumar() {
		// TODO Auto-generated method stub

	}

	private void multiplicar() {

	}

	public static void main(String[] args) {
		System.out.println("Introduce una cadena");
		Scanner sc = new Scanner(System.in);
		String cadena = sc.nextLine();

	}

}
