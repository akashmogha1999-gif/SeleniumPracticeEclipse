package Strings;                               //input-->a3b4c3d1----------output-->aaabbbbcccd

public class ExpandingString {

	public static void main(String[] args) {
		
		String s = "a1b2c3b4e5a2";
		
		for(int i=0 ; i<s.length() ; i=i+2) {  //outer loop. i+=2 (increases index by 2,bcz our string contains character-number pairs (a and 1 , b and 2 , two positions its taking))
			
			char ch = s.charAt(i);             // when i=0 then ch=a , i=2 then ch=b ....
			
			int no = s.charAt(i+1)-48;         //this extracts the number following character , ascii value of '0'=48 so s.charAt(0+1)=49 , n0=49-48=1 (repeation count)
			
			for(int j=1 ; j<=no ; j++) {       //inner loop , it repeats the character acc to number stored in no.
			
				System.out.print(ch);          // prints character each time as inner loop executes
			}
			
		}
		
	}
	
}
  // outer loop decides which character to print and inner loop decides how many times to print it.
 
  //    outerloop(i)    character(ch)    number(no)    printed

  //       0                  a               1            a
  //       2                  b               2            bb
  //       4                  c               3            ccc
  //       6                  b               4            bbbb
  //       8                  e               5            eeeee
  //       10                 a               2            aa

