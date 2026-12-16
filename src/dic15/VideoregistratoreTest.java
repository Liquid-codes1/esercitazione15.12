package dic15;

import java.util.Scanner;

public class VideoregistratoreTest 
{

	public static void main(String[] args) 
	{
		
		
		Videoregistratore mioVideo = new Videoregistratore();
		Scanner inputNumeri = new Scanner(System.in);
		
		System.out.println("Inserire il canale da registrare (dal 1 al 195)");
		mioVideo.setCanale(inputNumeri.nextInt());
		System.out.println("Inserire l'anno di registrazione (dal 2026 fino al 2028)");
		mioVideo.setAnno(inputNumeri.nextInt());
		System.out.println("Inserire il mese di registrazione in numeri");
		mioVideo.setMese(inputNumeri.nextInt());
		System.out.println("Inserire il giorno di registrazione in numeri (occhio alla corrispondeza giorno/mese)");
		mioVideo.setGiorno(inputNumeri.nextInt());
		System.out.println("Inserire da che ora si desidera registrare(dalle ore 0 alle ore 23)");
		mioVideo.setOra(inputNumeri.nextInt());
		System.out.println("Inserire da che minuto si desidera registrare(dal minuto 0 al 59)");
		mioVideo.setMinuti(inputNumeri.nextInt());
		System.out.println("Inserire la durata della registrazione in minuti (max 240");
		mioVideo.setDurata(inputNumeri.nextInt());
		
		mioVideo.registra();	

	}

}
