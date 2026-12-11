package com.example;

/* Estudio del modificador static.
 * 
 * Los elementos (variables y metodos) solamente pueden existir en el plano
 * de las clases y en el plano de las instancias.
 * 
 * Un elemento que vive, existe, en el plano de las clases es porque no necesita
 * de una instancia (objeto) para existir, y tiene el modificar static
 * 
 * Por otra parte, un elemento que se dice que vive, existe, en el plano
 * de las instancias es porque necesita de una instancia para poder existir */

public class AmbitoDelosElementos {

	static int contador = 3;
	int contador2 = 24;
	
	public static void main(String[] args) {
		
		System.out.println(contador);
		
		// var obj = new AmbitoDelosElementos();
		
		System.out.println(new AmbitoDelosElementos().contador2);
		
		var empleado1 = new Empleado();
		
		/* A los elementos static se accede prefijandolos con el nombre
		 * de la clase */
		System.out.println("La nacionalidad del empleado1 es: " 
		        + Empleado.NACIONALIDAD);
		
		/* Viendo lo anterior nos damos cuenta que el tipo enum es 
		 * eminentemente static */
	}
}
