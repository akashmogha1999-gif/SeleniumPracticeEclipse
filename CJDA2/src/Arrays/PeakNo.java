package Arrays;

public class PeakNo {
	public static void main(String[] args) {
	int a[]= {3,8,7,6,2,5,3,4,9,1};
	for(int i=1;i<a.length-1;i++) {
		
		if(a[i]>=a[i-1] && a[i]>=a[i+1]) {
			System.out.println(a[i]);
		 }
	   }
    }
}
