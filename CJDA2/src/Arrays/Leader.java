package Arrays;  //{3,8,4,7,6,2} , find and print leader element , if we take 3 , highest number on right side is 8 , if we take 4 , leader no is 7 ..so on//

public class Leader {
	public static void main(String[] args) {
		int a[]= {3,8,4,7,6,2};
		for(int i=0;i<a.length-1;i++) {
			int max=a[i+1];
			for(int j=i+1;j<a.length;j++) {
				if(a[j]>max) 
					max=a[j];
			}
			System.out.println(max);
		}
	}
}


