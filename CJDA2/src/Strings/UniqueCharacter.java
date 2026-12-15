package Strings;

public class UniqueCharacter {

	public static void main(String[] args) {     // indexof(j)=0.............indexof(a)=1
												//  lastindexof(j)=0.........lastindexof(a)=4
												// both index value same so its unique
		
		
		String s = "javaa";
		for(int i=0 ; i<s.length() ; i++) {
			if(s.indexOf(s.charAt(i)) == s.lastIndexOf(s.charAt(i))){
				System.out.println(s.charAt(i));
				
			}
		}
	}
}
