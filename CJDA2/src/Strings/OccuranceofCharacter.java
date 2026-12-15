package Strings;  // occurance of character in a string EX:java.....j-->1,a-->2,v-->1

public class OccuranceofCharacter {

	public static void main(String[] args) {
		
		String s = "java";
		char[] str = s.toCharArray();
		for( int i=0 ; i<s.length() ; i++) {
			int count = 1;
			for(int j=i+1;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
					str[j]= '\0';
				}
			}
			if(str[i]!= '\0') {
				System.out.println(s.charAt(i)+ " " +count);
			}
		}
	}
	
}
