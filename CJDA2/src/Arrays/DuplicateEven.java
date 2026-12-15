package Arrays;

public class DuplicateEven {
	public static void main(String[] args) {
		int a[]= {3,8,7,8,4,7,1,8,3};
		int v[]=new int[a.length];
		for (int i=0;i<a.length;i++) {
			if(v[i]!=1) {
			    int c=1;
				for(int j=1;j<a.length;j++) {
					if(a[i]%2==0)
					if(a[i]==a[j]) {
						c++;
						v[j]=1;
					}
				}
				if(c>1)
				System.out.println(a[i]);
			}
		}
	}
}


