
public class ReverseStringAtPosition {
public static void main(String[] args) {
	String s="My name is Insha";
	String[] a=s.split(" ");	
	for(int i=0;i<a.length;i++) {
		String rev="";
		for (int j = 0; j < a[i].length(); j++) {
			rev=a[i].charAt(j)+rev;
		}
		System.out.print(rev+" ");
		//System.out.print(reverse(a[i])+" ");
	}
	
}
//public static String reverse(String h) {
//	String r="";
//	for(int i=h.length()-1;i>=0;i--) {
//		r=r+h.charAt(i);
//	}
//	
//	return r;
//}
}
