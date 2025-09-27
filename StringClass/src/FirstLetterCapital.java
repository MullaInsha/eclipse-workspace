
public class FirstLetterCapital {
	public static void main(String[] args) {
		String s="my name is insha";
		String[] a=s.split(" ");	
		for(int i=0;i<a.length;i++) {
			char[] c=a[i].toCharArray();
			if(c[0]>='a' && c[0]<='z') {
				c[0]=(char) (c[0]-32);
				
			}
			a[i]=new String(c);
			System.out.print(a[i]+" ");
		}
		
	}
	
}
