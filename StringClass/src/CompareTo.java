//1>0=+ve
//1<0=-ve
//1==2 =0
//Substring hello,he string1.length-string2.length
//the one which is greater will come after
public class CompareTo {
public static void main(String[] args) {
//	String[] a= {"apple","mango","grape","watermelon"};
//	for (int i = 0; i < a.length; i++) {
//		for (int j = 0; j < a.length-1; j++) {
//			if(a[j].compareTo(a[j+1])>0) {
//				String temp=a[j];
//				a[j]=a[j+1];
//				a[j+1]=temp;
//			}
//		}
//	}
//	for (int i = 0; i < a.length; i++) {
//		System.out.println(a[i]);
//	}
	String[] a= {"apple","mango","grape","Watermelon"};
	for (int i = 0; i < a.length-1; i++) {
		for (int j = 0; j < a.length-i-1; j++) {
			if(a[j].compareToIgnoreCase(a[j+1])>0) {
				String temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
			}
		}
	}
	for (int i = 0; i < a.length; i++) {
		System.out.println(a[i]);
	}
	
}
}
