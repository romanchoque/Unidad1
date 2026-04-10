import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args){
		
		Scanner entrada = new Scanner(System.in);
		boolean primerIngreso=true;
		int cantidadDeDias=0;
		double tempMaxPorDia;
		double tempMax = 0;
		double tempPromedio= 0 ;
		double sumaTotalTemp=0;
		System.out.println("Ingrese la Cantidad de Dias que quiera registrar:");
		cantidadDeDias=entrada.nextInt();
        
        for (int i = 1; i <= cantidadDeDias ; i++) {
			
        System.out.println("Ingrese la Temperatura Max del dia:"+i);
        tempMaxPorDia=entrada.nextDouble();
        
        
            if (tempMaxPorDia > tempMax) {
    			tempMax = tempMaxPorDia;
    			                              
    		} 
            sumaTotalTemp += tempMaxPorDia;

            tempPromedio= sumaTotalTemp/cantidadDeDias;
            
		}
        System.out.println("La cantidad de dias registrados:"+cantidadDeDias);
        System.out.println("Temperatura Promedio:"+tempPromedio);
        System.out.println("Temperatura Mas Alta:"+tempMax);
	}

}

