package Arrays;

public class MaxEvenElements {
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7,8,9};
		int max=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max && a[i]%2==0) {
				max=a[i];
			}
		}
		System.out.println(max);
	}

}
