
public class BubbleSort {
	private static int[] a;
	private static int[] sortierteListe;
	public BubbleSort(int[] a) {
		this.a = a;
		sortierteListe = a.clone();
	}

	public int[] sortieren() {
		int zaehler = 0;
		int zaehler2 = 1;
		int zaehler3 = 0;
		int[] sortierteListe = new int[a.length];
		while(zaehler3 != 0) {
		
			
			if(zaehler > zaehler2) {
				exchange(zaehler, zaehler2);
				zaehler3++;
			}
			zaehler++;
			zaehler2++;
				
			
		
		
	}
		return sortierteListe;
	}

	public static void exchange(int stelle1, int stelle2) {
		int s = a[stelle1];	//5
		int s2 = a[stelle2]; //3
		sortierteListe[stelle1] = s2;
		sortierteListe[stelle2] = s;
	}
}
