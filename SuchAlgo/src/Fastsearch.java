import java.util.Random;

public class Fastsearch {
	public static long[] getSortedList(int laenge) {
		Random rand = new Random(111111);
		long[] zahlenliste = new long[laenge];
		long naechsteZahl = 0;

		for (int i = 0; i < laenge; i++) {
			naechsteZahl += rand.nextInt(3) + 1;
			zahlenliste[i] = naechsteZahl;
		}

		return zahlenliste;
	}

	public static void main(String[] args) {
		long x;
		final int ANZAHL = 20000000; // 20.000.000

		long[] a = getSortedList(ANZAHL); //erstellt eine sortierte liste
		long gesuchteZahl = a[0];
		long time = System.currentTimeMillis(); //nimmt die aktuelle system zeit
	   
		System.out.println(gesuchteZahl);
		System.out.println(fastsearch (0, ANZAHL -1, gesuchteZahl, a)); //Aufruf des Algorithmus
		System.out.println(System.currentTimeMillis() - time + "ms");//Berechent die differenz des vergangenen zeit und gibt sie aus 
 
		
	}
	public static long fastsearch(int von, int bis, long x, long[] a ) { //Methode des Algorithmus

		if (von < bis) {
			//luka = binär suche 
			//miku = interpolations suche 
			int luka = (von + bis) / 2; //binär suche teilt die liste in 2
			int miku = (int)(von + (bis - von) * (x - a[von]) / (a[bis] - a[von]));//interpolations suche errechnet anhand einer formel wo der gesuchte wert sein könte
			if (luka > miku) { //wenn das ergebnis der binär suche größer als das ergebnis der interpolations suche ist tauscht er die ergebnisse 
				int gumi = luka;//temporäre hilfs variable zum tauschen der werte 
				luka = miku;
				miku = gumi;

			}
			if (x == a[luka]) {
				return luka; //gibt das ergebnis der binär suche aus wenn es übereinstimmt
			} else if (x == a[miku]) { //gibt das ergebnis der interpolations suche aus wenn es übereinstimmt
				return miku;
			}
			else if (x < a[luka]) { //wenn der gesuchte wert ist links von luka der suchbereich wird eingeschränkt auf die linke seite
				return fastsearch(von, luka-1, x, a);
			}
			else if (x < a[miku]) {//wenn der gesuchte wert liegt zwischen miku und luka der suchbereich wird eingeschränkt 
				return fastsearch(luka+1, miku-1, x, a);
			}
			else {
				return fastsearch(miku+1, bis, x, a);//ist keiner der werte eingetroffen wiederholt sich der algorithmus sich mit anderen werten
			}
			
			

		}
		
		return -1;//ausgabe wenn der gesuchte wert nicht in der liste ist
	}

	
}
