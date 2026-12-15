package Practise;

public class JavaS {

	public static void main(String[] args) {
		int star=1;
        int space=7;
        int max=5;
        for(int i=1;i<=max;i++)
        {
            for(int j=1;j<=star;j++)
            {
                System.out.print(j);
            }
            for(int k=1;k<=space;k++)
            {
                System.out.print(" ");
            }
            if(i==max){
                star--;
                for(int l=star;l>=1;l--)
                {
                    System.out.print(l);
                }
            }
            else{
               for(int l=star;l>=1;l--)
                {
                    System.out.print(l);
                } 
            }
            System.out.println();
            space=space-2;
            star++;
        }
	}
}
	

