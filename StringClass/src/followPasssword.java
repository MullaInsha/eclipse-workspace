public class followPasssword {
public static void main(String[] args) {
		String a="MU1M2B3A4I";
		//int count=0;
		String b="";
		int sum=0;
		for(int i=0;i<a.length();i++) {
			char c=a.charAt(i);		
			if(c>='A'&&c<='Z') {
				//count++;
				b=b+c;
			}else if(c>='0'&&c<='9')
			{ 
				sum=sum+(c-'0');
			}
			
			
			
		}
		System.out.println(b.length()+b+sum);
}
	
			
		}

