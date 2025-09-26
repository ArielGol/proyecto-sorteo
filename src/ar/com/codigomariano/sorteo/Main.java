package ar.com.codigomariano.sorteo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		//List<String> participantes=new ArrayList<String>();
		
		String[] participantes=new String[10];
		String[] ganadores=new String[3];
		
		Scanner scanner=new Scanner(System.in);
		String nombre;
		Random r=new Random();
		
		for(int i=0;i<participantes.length;i++) {
			
			System.out.print("Ingresa tu nombre:");
			nombre=scanner.next();
			participantes[i]=nombre;
		}
		System.out.println(Arrays.toString(participantes));
		
		
		int contador=0;
		while(contador<3) {
		int cantidad=10;
		int aleatorio=r.nextInt(cantidad);
		ganadores[contador]=participantes[aleatorio];
		System.out.println("Felicitaciones "+ganadores[contador]+" !!!");
		contador++;
		}
		
		System.out.println(Arrays.toString(ganadores));
		
		System.out.print("Ingresa el nombre:");
		String participante=scanner.next();
		
		int posicion=busqueda(participantes,participante);
		System.out.println(posicion);
		
		if(posicion!=0) {
			System.out.println("El nombre "+participantes[posicion]+" se encontró en la posición "+posicion);
		}else {
			System.out.println("El nombre ingresado no se encontró");
		}
	

}
	
	public static int busqueda(String[] array,String nombre) {

		int posicion=0;
		
		for(int i=0;i<array.length;i++) {
			if(array[i].equals(nombre)) {
				posicion=i;
			}
		}
		
		return posicion;
	}
	
	
	
}