package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int opciones = 0,puntajemaspro =0;
		do {
			System.out.println("BIENVENIDO JUGADOR");
			System.out.println("Seleccione la opcion deseada");
			System.out.println("Opcion 1 :Registre puntaje de Chica Gamer");
			System.out.println("Opcion 2 :Mostrar el Puntaje mas Pro");
			System.out.println("Opcion 3 :SALIR WE");
			opciones = entrada.nextInt();
		

			switch (opciones) {
			case 1:
				System.out.println("Ingrese su puntaje porfavor");
				int puntajeingresado = entrada.nextInt();
				if (puntajeingresado > puntajemaspro) {
					puntajemaspro = puntajeingresado;
                break;
				}
			case 2:
				System.out.println("El puntaje mas Pro es:" + puntajemaspro);
				break;

			case 3:
				System.out.println("Adios Crack");
				return;

			default:
				System.out.println("OPCION NO VALIDA CAPITO");
			}
			
			

		} while(opciones !=3);
	}
}
