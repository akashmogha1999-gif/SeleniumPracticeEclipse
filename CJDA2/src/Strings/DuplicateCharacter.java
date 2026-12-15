package Strings;

public class DuplicateCharacter {

	public static void main(String[] args) {
		
		String s = "javaa";
		for(int i=0 ; i<s.length() ; i++) {
			if(s.indexOf(s.charAt(i)) != s.lastIndexOf(s.charAt(i)) && i==s.indexOf(s.charAt(i))){
				System.out.println(s.charAt(i));
             }
	    }
	}
}
