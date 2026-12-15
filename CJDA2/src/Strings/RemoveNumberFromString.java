package Strings;  // question : my2 Hi1 name3 luffy5 is4
                  // // output : Hi my name is luffy

import java.util.Arrays;


public class RemoveNumberFromString {

	public static void main(String[] args) {
		
		String s = "my2 Hi1 name3 luffy5 is4";
		 
	    String str[] = s.split(" ");
	    
	    String res[] = new String[str.length];
	    
	    for(int i=0 ; i<str.length ; i++) {
	    	
	    	String word = str[i].substring( 0 , str[i].length()-1);
	    	int index = str[i].charAt (str[i].length()-1)- 48 ;
	    	res[index-1] = word;
	    	
	    }
		
	    System.out.print(Arrays.toString(res));
		
	}
}
