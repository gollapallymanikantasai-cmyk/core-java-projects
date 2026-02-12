
public class Zeros {

	public static void main(String[] args) {
		int[] a = { 1, 2, 0, 5, 0, 0 };
		

		int end = a.length - 1;
		int start = 0;
		while(start<end) {
			if(a[start]==0) {
				int temp=a[start];
				a[start]=a[end];
				a[end]=temp;
				end--;
			}
			else {
				start++;
			}
			
		}
	
		for (int e : a) {
			System.out.print(e + " ");
		}

	}

}
