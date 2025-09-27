
public class NumberOfVowels {
public static void main(String[] args) {
	String s = "orIHAGDange";
	String a=s.toLowerCase();
	int count = 0;
	for (int i = 0; i < s.length(); i++) {
//		char c = s.charAt(i);
		char c = a.charAt(i);
		if (c=='a'|| c=='e' || c=='i' || c=='o' || c=='u') {
			count++;
		}
		//System.out.println(count);
	}
	System.out.println(count);
}
}
