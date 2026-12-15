package Arrays;

import java.util.Arrays;
public class MoveZero {
	public static void main(String[] args) {
		int a[]= {3,8,0,5,0,0,7,2,0};
		int b[]=new int [a.length];
		for(int i=0,j=0;i<a.length;i++) {
			if(a[i]!=0) {
				b[j++]=a[i];
			}
		}
		System.out.println(Arrays.toString(b));
	}
}
