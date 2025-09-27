public class SmallestLengthString {
public static void main(String[] args) {
	String[] s= {"apple","watermelon","kiwi","banana"};
	String small=s[0];
	for (int i = 0; i < s.length; i++) {	
			if(s[i].length()<small.length()) {
				small=s[i];
			}			
	}
	System.out.println(small);
    
	
}
}
