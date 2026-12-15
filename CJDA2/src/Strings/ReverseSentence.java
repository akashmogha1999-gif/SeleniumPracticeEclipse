package Strings;                          // INPUT --> HI MY NAME IS LUFFY
					                     // output--> YF FU LSIE MA NYMIH
	public class ReverseSentence {

		public static void main(String[] args) {
			
			String  s = "HI MY NAME IS LUFFY";
			String s1 = s.replaceAll(" " ,"");  //-->HIMYNAMEISLUFFY
			int index = s1.length()-1;
			
			for(int i=0 ; i<s.length() ; i++) {
				if(s.charAt(i) == ' ') {
					System.out.print(" ");
				}
				else {
					System.out.print(s1.charAt(index--));
				}
			}
			
			
		}
}
