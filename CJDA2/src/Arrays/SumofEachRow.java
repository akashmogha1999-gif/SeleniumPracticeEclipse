package Arrays;

public class SumofEachRow {
	public static void main(String[] args) {
		int a[][]= {{1,2,3},{7,8,9}};
		for(int i=0;i<a.length;i++) {
			int sum=0;
			for(int j=0;j<a[i].length;j++) {
				sum+=a[i][j];
				
			}
			System.out.println("Sum of " + i + " row is : " +sum);
		}
	}
}
