package ejercicio1;

import java.util.Scanner;

public class Ejercici01 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Escriba su nombre de Chica gamer: ");
		String nombredechicagamer = entrada.next();
		
		System.out.println("Escriba la cantidad de misiones completadas: ");
		int misionescompletadas = entrada.nextInt();
		
		String niveldechicagamer;
		if (misionescompletadas == 0 ) {
			// JugadorNovato
			niveldechicagamer = "Novata";
		} else if (misionescompletadas >= 1 && misionescompletadas <=5) {
			// JugadorPrincipiante
			niveldechicagamer = "Principiante";
		} else if (misionescompletadas >= 6 && misionescompletadas <=15) {
			// JugadorExperimentado
			niveldechicagamer = "Experimentada";
		} else if (misionescompletadas >= 15) { 
			// JugadorVeterano
			niveldechicagamer = "Chica Gamer Experimentada";
		} else {
			niveldechicagamer = "VALOR INCORRECTO";
		}
		System.out.println("Nombre de Chica Gamer: " +nombredechicagamer );
		System.out.println("Misiones Completadas: " +misionescompletadas);
		System.out.println("Nivel de Chica Gamer: " +niveldechicagamer);
		

		

	}

}
