import java.util.Random;

public class Listgen {

	public static long[] getSortedList(int laenge){
		Random rand = new Random(111111);
		long[] zahlenliste = new long[laenge];
		long naechsteZahl = 0;
		
		for(int i = 0; i < laenge; i++){
			naechsteZahl += rand.nextInt(3)+1;
			zahlenliste[i] = naechsteZahl;
		}
		
		return zahlenliste;
	}
	
	public static void main(String[] args){
		final int ANZAHL = 20000000; //20.000.000
		
		long[] a = getSortedList(ANZAHL);
		long gesuchteZahl = 11111112;
		
		long time = System.currentTimeMillis();//nimmt startzeit 
		
		for(int i = 0; i < a.length; i++)//if-statement sagt aus das er bei index 0 anfängt und solange geht wie groß das array geht 
			if(a[i] == gesuchteZahl)//gleicht array wert mit dem gesuchten wert ab 
				System.out.println(i);
			
		System.out.println(System.currentTimeMillis() - time + "ms");//berechnet differenz zwischen anfangszeit und endzeit und gibt diese aus 
		
		//for(long x: a)
		//	System.out.println(x);		
		
	}
}