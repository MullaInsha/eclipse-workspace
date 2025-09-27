
public class LowerToUpper {
	public static void main(String[] args) {
	       String s = "Pineapple123...";
	       char[] ch = s.toCharArray();
	       for (int i = 0; i < ch.length; i++) {
	    	   if (ch[i] >= 'a' && ch[i] <= 'z') {
	    		   ch[i] = (char) (ch[i] - 32);
	    	   }
	       }
	       String res = new String(ch);
		    System.out.println(res);
		}
}
