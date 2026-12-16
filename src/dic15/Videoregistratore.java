package dic15;

import java.util.Scanner;

public class Videoregistratore 
{
	private int canale; //in Lombardia, presupponendo che abbiamo un'antenna ed escludiamo i doppioni e i canali radio, ci sono dai 170 ai 195 canali televisivi. Restiamo su 195.
	private int anno;
	private int mese;
	private int giorno;
	private int ora;
	private int minuti;
	private int durata;
	
	Scanner inputNumeri = new Scanner(System.in);
	
	//------------------------------------------------------------------------------------
	
	
	public void setCanale(int canale)
	{
		boolean range = true;
		
		do
		{
			if(canale <= 0 || canale > 195)
			{
				System.out.println("");
				System.out.println("Si prega di inserire un canale nel range proposto (1 - 195");
				canale = inputNumeri.nextInt();
				System.out.println("");
			}else
			{
				this.canale = canale;
				range = false;
			}
		} while(range);
	}
	
	public int getCanale()
	{
		return canale;
	}
	
	
	
	public void setAnno(int anno)
	{
		boolean range = true;
		
		do
		{
			if(anno < 2026 || anno > 2028)
			{
				System.out.println("");
				System.out.println("Si prega di inserire un anno maggiore o pari a quello corrente!");
				anno = inputNumeri.nextInt();
				System.out.println("");
			}else
			{
				this.anno = anno;
				range = false;
			}
		}while(range);
	}
	
	public int getAnno()
	{
		return anno;
	}
	
	
	public void setMese(int mese)
	{
		boolean range = true;
		
		do
		{
			if (mese <= 0 || mese > 12)
			{
				System.out.println("");
				System.out.println("Si prega di inserire un mese esistente!");
				mese = inputNumeri.nextInt();
				System.out.println("");
				
			}else if (anno <= 2026 && mese < 12)
			{
				System.out.println("");
				System.out.println("Il mese in cui registrare non può essere precedente a quello corrente! Si prega di inserire un mese valido");
				mese = inputNumeri.nextInt();
				System.out.println("");
			}else
			{
				this.mese = mese;
				range = false;
			}
		}while(range);
	}
	
	public int getMese()
	{
		return mese;
	}
	
	
	public void setGiorno(int giorno)
	{
		boolean range = true;
		
		do
		{
		if(giorno <= 0 && giorno > 31)
		{
			System.out.println("");
			System.out.println("Si prega di inserire un giorno esistente!");
			giorno = inputNumeri.nextInt();
			System.out.println("");
		}else if(mese == 4 && giorno >= 31)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare la corrispondenza giorno/mese!");
			giorno = inputNumeri.nextInt();
			System.out.println("");	
		}else if(mese == 6 && giorno >= 31)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare la corrispondenza giorno/mese!");
			giorno = inputNumeri.nextInt();
			System.out.println("");		
		}else if(mese == 9 && giorno >= 31)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare la corrispondenza giorno/mese!");
			giorno = inputNumeri.nextInt();
			System.out.println("");	
		}else if(mese == 11 && giorno >= 31)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare la corrispondenza giorno/mese!");
			giorno = inputNumeri.nextInt();
			System.out.println("");	
		}else if(mese == 2 && giorno >= 28)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare la corrispondenza giorno/mese!");
			giorno = inputNumeri.nextInt();
			System.out.println("");	
		}else
		{
			this.giorno = giorno;
			range = false;
		}
	}while(range);
	}
	
	public int getGiorno()
	{
		return giorno;
	}
	
	
	public void setOra(int ora)
	{
		boolean range = true;
		
		do
		{
			if(ora < 0 || ora > 23)
			{
				System.out.println("");
				System.out.println("Si prega di inserire un'ora valida");
				ora = inputNumeri.nextInt();
				System.out.println("");	
			}else
			{
				this.ora = ora;
				range = false;
			}
		}while(range);
	}
	
	
	public int getOra()
	{
		return ora;
	}
	
	
	
	
	public void setMinuti(int minuti)
	{
		boolean range = true;
		
		do
		{
			if(minuti < 0 || minuti > 59)
			{
				System.out.println("");
				System.out.println("Si prega di inserire dei minuti validi");
				minuti = inputNumeri.nextInt();
				System.out.println("");	
			}else
			{
				this.minuti = minuti;
				range = false;
			}
		}while(range);
	}
	
	
	public int getMinuti()
	{
		return minuti;
	}
	
	
	
	public void setDurata(int durata)
	{
		boolean range = true;
		
		do
		{
			if(durata <= 0 || durata > 240)
			{
				System.out.println("");
				System.out.println("Si prega di inserire una durata di registrazione valida");
				durata = inputNumeri.nextInt();
				System.out.println("");	
			}else
			{
				this.durata = durata;
				range = false;
			}
		}while(range);
	}
	
	
	public int getDurata()
	{
		return durata;
	}
	
	
	public void registra()
	{
		System.out.println("");
		System.out.println("Avvio della registrazione:");
		System.out.println("");
		System.out.println("Canale di registrazione: " + getCanale() + ";");
		System.out.println("Data e ora prevista della registrazione: " + getGiorno() + "/" + getMese() + "/" + getAnno() + " dalle " + getOra() + ":" + getMinuti() + ";");
		System.out.println("Durata prevista della registrazione: " + getDurata() + " minuti;");
	}
	
	
	
	
	
}
