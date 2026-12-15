package Strings;          //same as StringOccurance program

public class CompressingString {

	public static void main(String[] args) {
		
		String s ="abbcccddddeeeee";
		
		int count=1;
		
		for(int i=0 ; i<s.length() ; i++) {
			if( i+1<s.length() && s.charAt(i)==s.charAt(i+1)) {
				
				count++;
			}
			else {
				System.out.print(s.charAt(i)+""+count);
				count=1;
			}
		}
		
		System.out.print(s.charAt(s.length()-1)+""+count);
		
	}
}
