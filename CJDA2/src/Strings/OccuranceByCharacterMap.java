package Strings;

import java.util.LinkedHashMap;

public class OccuranceByCharacterMap {

	public static void main(String[] args) {
		
	String s="javaa";
	
	LinkedHashMap<Character,Integer> map = new LinkedHashMap<Character, Integer>();
	for(int i=0 ; i<s.length() ;i++) {
		if(!map.containsKey(s.charAt(i))) {  //it comes inside loop and check the character j , if it is present or not , if present it goes to else loop like a character
			map.put(s.charAt(i), 1); //it gets one character and occurance for one time.....like j,1....a,1 later it becomes a,2			
		}
		else {
			map.put(s.charAt(i), map.get(s.charAt(i)) + 1);//by map.get(s.charAt(i)) i will get the number of times that particular value is present in map.
		}
	}
	System.out.println(map);
		
	}
}
