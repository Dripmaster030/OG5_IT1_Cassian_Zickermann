
public class BubbleSortTest {
public static void main(String[] args) {
	int[] a = new int[]{1,5,3};
	BubbleSort b1 = new BubbleSort(a);
	int[] b = b1.sortieren();
	for(int i = 0; i<b.length;i++) {
		System.out.println(b[i]);
	}
}
}
