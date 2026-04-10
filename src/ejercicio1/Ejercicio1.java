package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("Escriba el nombre de la experiencia: ");

		String nombreExperiencia = entrada.next();
		
		System.out.println("Escriba la cantidad de visitas de la experiencia: ");
		
		int numerodevisitas = entrada.nextInt();
		
		System.out.println("Indique la cantidad de robux de la entrada de la experiencia: ");
		
		int preciondelaentrada = entrada.nextInt();

		System.out.println("¿La experiencia esta destacada?" 
		+ "Ingrese S para Si o N para No");
		boolean esDestacado; 
		char decision = entrada.next().charAt(0);
		
		if (decision == 's' ||decision == 'S' ) {
		esDestacado = true;
		}else {

		esDestacado	= false;		
		}
		int ganancia = numerodevisitas * preciondelaentrada;
		
		String rangoDesarrollador;
		if (numerodevisitas >= 0 && numerodevisitas <=1000) {
			// Novato
			rangoDesarrollador = "Novato";
		} else if (numerodevisitas >= 1001 && numerodevisitas <=50000) {
			// Promesa
			rangoDesarrollador = "Promesa";
		} else if (numerodevisitas >= 50001 && numerodevisitas <=500000) {
			// Desarrollador Pro
			rangoDesarrollador = "Desarrollador Pro";
		} else if (numerodevisitas >= 500001) { 
			// Dueño de Estudio
			rangoDesarrollador = "Dueño de Estudio";
		} else {
			rangoDesarrollador = "VALOR INCORRECTO";
		}
		
		
		System.out.println("Experiencia: " + nombreExperiencia);
		System.out.println("Cantidad de visitas: " + numerodevisitas);
		System.out.println("Precio de entrada: " + preciondelaentrada + "Robux");
		System.out.println("Estado en Front Page: " + esDestacado);
		System.out.println("Ganancia: " + ganancia + "Robux");
		System.out.println("Rango del desarrollador: " + rangoDesarrollador);
		

	
	
	}

}
