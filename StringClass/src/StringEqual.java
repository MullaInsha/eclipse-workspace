//How to create String object
//1. using String literal
//  String variable = String literal....eg.- String s = "busrger"
//2. Using new keyword
//  String variable = new String(String Literal);
//eg.- String s = new String("pizza")
//if we create a string object using literal then object is created in a string constat pool
//where if the object already exist it returns the address of the same object. 
//if we create a object using new keyword object is created in the heap area and address is return.  
//along with that one more object is created in the string constat pool whrere address will return in the JVM.
public class StringEqual {
   public static void main(String[] args) {
		String s1 = "burger";
	
		String s2 = "burger";
		String s3 = "burger";
		System.out.println(s1 == s2);
		
		String s4 = new String("pizza");
	
		String s5 = new String("pizza");
		System.out.println(s4 == s5);

	}
}
