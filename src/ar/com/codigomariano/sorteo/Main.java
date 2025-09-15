package ar.com.codigomariano.sorteo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		List<String> participantes=new ArrayList<String>();
		Scanner scanner=new Scanner(System.in);
		String nombre;
		Random r=new Random();
		
		for(int i=0;participantes.size()<10;i++) {
			
			System.out.print("Ingresa tu nombre:");
			nombre=scanner.next();
			participantes.add(nombre);
		}
		System.out.println(participantes);
		
		
		int contador=0;
		while(contador<3) {
			int cantidad=10;
			int aleatorio=r.nextInt(cantidad);
			System.out.println("Felicitaciones "+participantes.get(aleatorio)+" !!!");
			participantes.remove(aleatorio);
			cantidad-=1;
			contador++;
		}

	

}
}