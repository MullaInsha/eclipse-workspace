public class NumberOfTimeHi {
public static void main(String[] args) {
	String s="xxhixxhixxxxhixxhixhi";
	System.out.println(countHi(s));
		
}
public static int countHi(String s) {
	if(s.contains("hi")) {
		return 1+countHi(s.substring(s.indexOf("hi")+2));
	}
	else {
		return 0;
	}
}



}

//package practice;
////wap to count the no substring present in a string
//public class Strings22 {
//public static void main(String[] args) {
//	String s1="xxhixxhixxhixxxxhixhi";
//	String s2="hi";
//	System.out.println(countHi(s1,s2));
//	
//	
//	}
//public static int countHi(String s1, String s2)
//{
//	if(s1.indexOf(s2)!=-1)//(s1.contains("hi"))
//	{
//		return 1+countHi(s1.substring(s1.indexOf(s2)+2),s2);
//	}else {
//		return 0;
//	}
//}
//}
