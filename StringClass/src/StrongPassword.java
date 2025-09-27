import java.util.Scanner;

public class StrongPassword {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("enter password");
	String a=s.next();
	if(a.length()>=8) {
		boolean lower=false,upper=false,special=false,digit=false;
		for(int i=0;i<a.length();i++) {
			char ch=a.charAt(i);
			if(ch>='A' && ch<='Z') {
				upper=true;
			}else if(ch>='a' && ch<='z') {
				lower=true;
			}else if(ch>='0' && ch<='9') {
				digit=true;
			}else {
				special=true;
			}
		}
		if(lower&&upper&&special&&digit)
		{
			System.out.println("Strong password");
		}
		else {
			System.out.println("Not a strong password");
		}
	}
	else {
		System.out.println("Length is not 8");
	}
}
}
