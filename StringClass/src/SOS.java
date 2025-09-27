import java.util.Iterator;

public class SOS {
public static void main(String[] args) {
	String s1="SOSSPSSQS";
	String original="";
	int n=s1.length()/3;
	for(int i=0;i<n;i++) {
		original=original+"SOS";
	}
	System.out.println(s1);
	System.out.println(original);
	int count=0;
	for (int i = 0; i < s1.length(); i++) {
		if(s1.charAt(i)!=original.charAt(i)) {
			count++;
		}
	}
	System.out.println(count);
}
}
