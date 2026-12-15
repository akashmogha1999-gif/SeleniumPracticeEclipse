package Strings;  // input--> hi my name is luffy. , output--> Hi My Name Is Luffy.

public class FirstLetterCapital {
	
	public static void main(String[] args) {
	
		String s = "hi my name is luffy";
	    
		String s1[] = s.split(" ");	//it seperates the sentence wherever it finds a space, like  s1[0]=hi (hi=index0) , (my=index1) s1[1]=my.....
		
	    
		for(int i=0 ; i<s1.length ; i++) { // s1.length is 5 , bcz we hav 5 words , therefore loop executes 5 times
	    	
	    	
			String word = s1[i];//line takes one word at a time from array and store in variable word , 1st iteration: word="hi", 2nd iteration: word="my"....
			
	    	
			System.out.print(Character.toUpperCase(word.charAt(0)) + word.substring(1) + " ");
		//charAt(0)	--it retrives the character present at index 0 , in my charAt(0) returns 'm' and Character.toUpperCase('m') this converts h into uppercase H
		// subString(1)--> it retrieves the characters starting fromindex 1 until the end of word.
		// word.charat(0)-->h , word.subString(1)-->ello	
			
			
			
	    }
	

}
}
