

public class Bubble {

public static int[] bubblesort(int miku[]) {
	boolean checker = true;
	while (checker == true) {
		
	
	for (int i = 0; i < miku.length; i++) {
		if (miku[i] < miku[i+1]) {
		checker = true;
		int luka = miku[i];	
		miku[i] = miku[i+1];
		miku[i+1] = luka;
		
		}
		checker = false;
	}
	
}
	return miku;	
}
}
