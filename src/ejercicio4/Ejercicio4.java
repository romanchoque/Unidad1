package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		int cantidadPartidos = 0;
		int cantidadGolesTotal = 0;
		int cantidadGoles;
		double promedio = 0;
		System.out.println("Ingrese la Cantidad de Partidos Jugados ");
		cantidadPartidos = entrada.nextInt();
		for (int i = 1; i <= cantidadPartidos; i++) {

			System.out.println("Ingrese la Cantidad de Goles en el " + i + ": ");
			cantidadGoles = entrada.nextInt();

			cantidadGolesTotal = cantidadGolesTotal + cantidadGoles;

			promedio = cantidadGolesTotal / cantidadPartidos;

		}
		System.out.println("La cantidad total de sus goles es:" + cantidadGolesTotal);
		System.out.println("El promedio de sus goles es :" + promedio);

	}

}

/*
 * 🏟️ Ejercicio 4 — Estadísticas Mundial 2026 Falta poco para el mundial. 🌎 Un
 * periodista deportivo te pidió un programa para seguir de cerca el rendimiento
 * de un goleador. Tu misión es registrar los goles partido tras partido y sacar
 * el promedio final. Consigna: El sistema debe procesar la información de un
 * jugador durante el torneo usando bucles para automatizar la carga. El
 * programa debe: Definir la cantidad de partidos: Pedir al usuario cuántos
 * partidos jugó el jugador (esto definirá cuántas vueltas da el bucle). Carga
 * de datos: Pedir la cantidad de goles en cada partido (Partido 1, Partido 2,
 * etc.). 🔄 Acumular: Ir sumando todos los goles ingresados en una variable (el
 * acumulador). Mostrar el total: Al final, mostrar la cantidad total de goles.
 * Cálculo del Promedio: Dividir el total de goles por la cantidad de partidos.
 * 🧮 Ejemplo de interacción: Resultado final: Goles totales: 3 Promedio de gol:
 * 1.0 por partido.
 * 
 * 🧠 Conceptos a aplicar: Bucle for: Ideal para cuando sabemos exactamente
 * cuántos datos vamos a pedir. Acumuladores: Una variable (ej: sumaGoles) que
 * se actualiza en cada vuelta: sumaGoles = sumaGoles + golesNuevos o bien
 * sumaGoles += golesNuevos Contadores: Para llevar el número de partidos.
 * Promedios: Ojo acá, usá double para el promedio si querés que dé con
 * decimales (ej: 1.5 goles). 📚 Material de ayuda: For:
 * https://github.com/psebastian92/sentenciaFor
 */
