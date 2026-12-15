package Arrays;

import java.util.Arrays;
public class SubArray {
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7};
		int n=3;
		for(int i=0;i<=a.length-3;i++) {
			int b[]=new int[n];
			for(int j=0;j<n;j++) {
				b[j]=a[i+j];
			}
		System.out.println(Arrays.toString(b));
	}
  }
}
