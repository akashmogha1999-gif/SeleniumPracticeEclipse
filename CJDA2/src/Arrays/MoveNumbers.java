package Arrays;

 import java.util.Arrays;
public class MoveNumbers {
	public static void main(String[] args) {
		int a[]= {3,8,7,9,4,6,12,17,100,444,777,4477};
		int b[]=new int[a.length];
		int j=0;
		for(int i=0;i<a.length;i++) {
			if(a[i] % 2==0) {
				b[j++]= a[i];
			}
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==1) {
				b[j++]=a[i];
			}
			
		}
		System.out.println(Arrays.toString(b));
	}
}
