
public class Test {
public static void main(String[] args) {
	int[] miku = {4, 0, 7, 1, 2, 5, 3, 6};
	long[] luka = {4, 0, 7, 1, 2, 5, 3, 6};
//	Bubble.bubblesort(miku);
//	System.out.println(miku[5]);
	Quicksort.sortiere(luka);
	for (int i = 0; i < luka.length; i++) {
		System.out.println(luka[i]);
	
	}
	
}
}



