package codigosiniciales;

import java.util.Scanner;

public class SegundoCodigo {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

//		Sirve para mostrar informacion en la pantalla
		System.out.println("Lluvia de Agua");

		// Se utiliza para declarar una variable
		System.out.println("Ingrese su nombre");
		String nombre = entrada.next();// PARA STRING next()

		// Declarar variable entera y asignar por programa
		System.out.println("Ingrese su edad");
		int edad = entrada.nextInt();

		// Declarar variable flotante y asignar por programa
		System.out.println("Ingrese su altura");
		double altura = entrada.nextDouble();

		// Declarar variable char y asignar por programa
		System.out.println("Ingrese la primera letra de su genero");
		char genero = entrada.next().charAt(0);
//			Para CHAR next () . charAt(0)

		System.out.println("Nombre: " + nombre);
		System.out.println("Edad: " + edad);
		System.out.println("Altura: " + altura);
		System.out.println("Genero: " + genero);

	}

}
