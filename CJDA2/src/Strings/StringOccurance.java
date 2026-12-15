package Strings;

public class StringOccurance {

	public static void main(String[] args) {
		
	String s = "abbcccddddeeeee";
	
	for(int i=0 ; i<s.length();) {         //starts from index 0 n selects each new character group. 
		
		char ch = s.charAt(i);             //extracts the character , intially ch=a.
		int no = 0;                        //intially count is zero.
		 
	    for(int j=i ; j<s.length();j++) {  //check how many times selected character is repeated continuously.
		
		if(ch==s.charAt(j)) {              //if the character matches increase the count,if character doesnot match stop the inner loop.
			no++;
		}
		else {
			break ;
		}
	}
	
	System.out.print(ch);                   // here prints the character followed by its occurance count.
	System.out.print(no);  
	
	i = i+no;                               //moves the outer loop to next character group. bcz we need to skip the number of repeated characters we just counted
  
	 }

   }

}
  //     i    ch    no     output
  //	0     a     1       a1 
  //	1     b		2       b2
  //	3	  c     3       c3
  //    6     d     4       d4
  //	10    e     5       e5



















