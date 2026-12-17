
public class Quicksort {

		public static void sortiere(long[] zahlen) {
			quicksort(zahlen, 0, zahlen.length-1);
		}

		private static void quicksort(long[] zahlen, int links, int rechts) {
			if (links < rechts) {
				int pivot = partition(zahlen, links, rechts);
				quicksort(zahlen, links, pivot);
				quicksort(zahlen, pivot + 1, rechts);
			}
		}

		private static int partition(long[] zahlen, int links, int rechts) {
			long pivot = zahlen[(links + rechts) / 2];
			
			int l = links-1;
			int r = rechts+1;
			while (l<r) {
				do{
					l++;
				}while (zahlen[l] < pivot);
				do{
					r--;
				}while (zahlen[r] > pivot);
					
				if (l < r) {
					long tmp = zahlen[l];
					zahlen[l] = zahlen[r];
					zahlen[r] = tmp;
				}
			}
			return r;
		}

	}



