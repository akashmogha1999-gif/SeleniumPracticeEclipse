package Arrays;

import java.util.Arrays;
public class MergeArray {
	public static void main(String[] args) {
		int a[]= {3,5,9,6,2};
		int b[]= {4,7,1,8};
		int c[]=new int[a.length+b.length];
		int k=0;
		for(int i=0;i<a.length;i++) {
			c[k++]=a[i];
			}
		for(int i=0;i<b.length;i++) {
			c[k++]=b[i];
		}
		System.out.println(Arrays.toString(c));
	}
}
	
		

