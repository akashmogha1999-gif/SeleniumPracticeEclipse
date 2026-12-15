package Arrays;//another way in notes

public class OccuranceAll {
	public static void main(String[] args) {
		int a[]= {3,8,7,8,4,7,1,8,3};
		int v[]= {0,0,0,0,0,0,0,0,0};
		int c=0;
			for(int i=0;i<a.length;i++) {
				if(v[i]!=0) {
					c++;
					continue;
				}
				c=1;
				for(int j=i+1;j<a.length;j++) {
					if(a[i]==a[j]) {
						c++;
						v[j]=1;
					}
				}
				System.out.println(a[i]+"-->"+c);
			}
	}
}
