package program;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;

public class revision {
	static TreeMap<Integer,String> map=new TreeMap<>();
public static void main(String[] args) {
	
	map.put(1,"I");
	map.put(5,"V");
	map.put(4, "IV");
	map.put(10,"X");
	map.put(9, "IX");
	map.put(50,"L");
	map.put(40, "XL");
	map.put(100,"C");
	map.put(90, "XC");//
	map.put(500,"D");
	map.put(400, "CD");
	map.put(1000,"M");
	map.put(900,"CM");//
	
	int number=54;
	System.out.println(toRoman(number));
	
	
	
	
}
public static String toRoman(int number) {
	int m=map.floorKey(number);
	if(number==m) {
		//System.out.println(m);
		return map.get(number);
	}
	return map.get(m)+toRoman(number-m);
	
}
		
//		
//	Map<Integer,Character> map=new HashMap<>();
//	map.put(1,'I');
//	map.put(5,'V');
//	map.put(10,'X');
//	map.put(50,'L');
//	map.put(100,'C');
//	map.put(500,'D');
//	map.put(1000,'M');
//	int a=54;
//	String s="";
//	while(a!=0) {
//		int d=a%10;
//		s=s+map.get(d);
//		a=a/10;
//	}
//}
//	for (int i = 1; i <=5; i++) {
//		for (int j = 1; j <=5; j++) {
//			if(i==5/2+1 || j==5/2+1) {
//			System.out.print("* ");
//			}else {
//				System.out.print("  ");
//			}
//		}
//		System.out.println();
//		
		
//		int n=7;
//		for (int i = 1; i <=n; i++) {
//			for (int j = 1; j <=n; j++) {
//				if (i==n/2+1 || j==n/2+1 ) {
//					System.out.print("* ");
//				} else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
//		for (int j = 0; j < 5; j++) {
//			if(i>=j ) {
//			System.out.print("* ");
//			}else {
//				System.out.print("   ");
//			}
//		}
//		System.out.println();
	

//	public static String reverse(String s) {
//		String r="";
//		for(int i=s.length()-1;i>=0;i--) {
//			r=r+s.charAt(i);
//		}
//		return r;
//	}
//	public static int[] remove(int[] a,int index) {
//		int[] b=new int[a.length-1];
//		if(index<0 || index>a.length) {
//			System.out.println("wrong");
//		}
//		for (int i = 0; i < b.length; i++) {
//			if(index>i){
//				b[i]=a[i];
//			}else {
//				b[i]=a[i+1];
//			}
//		}
//		
//		return b;
//	}

//	int a[]= {3,6,2,7,9};
//	for (int i = 1; i < a.length; i++) {
//		int temp=a[i];
//		int j=i;
//		while(j>0 && a[j-1]>temp) {
//			a[j]=a[j-1];
//			j--;
//		}
//		a[j]=temp;
//	}
//	for (int i = 0; i < a.length; i++) {
//		System.out.println(a[i]);
//	}
//	int i = 0;
//	int[] a={7,3,2,8,4};//2 
//	int search=8;
//	int low=0;
//	int high=a.length-1;
//	int mid=0;
//	
//	while(low<=high) {
//		mid=(low+high)/2;
//		if(a[mid]==search) {
//			System.out.println(mid);
//			break;
//		}else if(a[mid]<search) {
//			low=mid+1;
//			
//		}else {
//			high=mid-1;
//		}
//	}
//
//	if(low>high) {
//		System.out.println("not");
//	}
//	


//	for (; i < a.length; i++) {
//		if(a[i]==search) {
//			System.out.println(i);
//		}
//	}
//	if(i==a.length) {
//		System.out.println("not present");
//	}
//	for (int i = 1; i < a.length; i++) {
//		
//	}
//     int[] a= {3,4,1,6,5};
//	for (int i = 0; i < a.length; i++) {
//		int small=i;
//		for (int j = i+1; j < a.length; j++) {
//			if(a[j]<a[small]) {
//				small=j;
//			}
//		}
//		int temp=a[i];
//		a[i]=a[small];
//		a[small]=temp;
//		
//	}
//	for (int j = 0; j < a.length; j++) {
//		System.out.println(a[j]);
//	}

//	int[] a={7,3,2,4,8};//3 7 2 4 8 //3 2 4 7 8
//	for (int i = 0; i < a.length-1; i++) {
//		for (int j = 0; j < a.length-i-1; j++) {
//			if(a[j]>a[j+1]) {
//				int temp=a[j];
//				a[j]=a[j+1];
//				a[j+1]=temp;
//			}
//		}
//	}
//	for (int j = 0; j < a.length; j++) {
//		System.out.println(a[j]);
//	}
	
//	int[] b=new int[a.length];
//	for (int i = 0; i < b.length; i++) {
//		b[i]=a[i];
//	}
//	for (int i = 0; i < b.length; i++) {
//		System.out.print(b[i]+" ");
//	}
//	System.out.println();
//	for (int i = 0; i < a.length; i++) {
//		for (int j = i+1; j < b.length; j++) {
//			if(a[j]<a[i]) {
//				int temp=a[i];
//				a[i]=a[j];
//				a[j]=temp;
//			}
//		}
//		
//	}
//	for (int i = 0; i < b.length; i++) {
//		System.out.print(a[i]+" ");
//	}
//	int gsum=0;int bsum=0;
//	for (int i = 0; i < b.length; i++) {
//		if(a[i]==b[i]) {
//			gsum=gsum+a[i];
//		}else {
//			bsum=bsum+a[i];
//		}
//	}
//	System.out.println(gsum-bsum);
////	int[] b= {8,7,4,3,5,2};
//	for (int i = 0; i < b.length; i++) {
//		boolean isleader=true;
//		for (int j = i+1; j < b.length; j++) {
//			if(b[j]>b[i]) {
//				isleader=false;
//			}
//		}
//		if(isleader) {
//			System.out.println(b[i]);
//		}
//	}
//	int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
//	for (int i = 0; i < a.length; i++) {
//		int large=a[i][0];
//		for (int j = 0; j < a.length; j++) {
//		
//			if(a[i][j]>large) {
//				large=a[i][j];
//			}
//		}
//		System.out.println(large);
//	}
//	char[] c= {'i','n','s','h','a'};
//	for (int i = 0; i < c.length; i++) {
//		for (int j = i+1; j < c.length; j++) {
//			if(c[i]<c[j]) {
//				char temp=c[i];
//				c[i]=c[j];
//				c[j]=temp;
//			}
//		}
//	}
//	for (int i = 0; i < c.length; i++) {
//		System.out.print(c[i]+" ");
//	}
//	int[] a= {2,13,23,1,3,5,7,12,34,56,78};
//	for (int i = 0; i < a.length; i++) {
//		if(a[i]!=0 && a[i]!=1) {
//			int count=2;
//			for (int j = 2; j < a[i]/2; j++) {
//				if(a[i]%j==0) {
//					count++;
//				}
//			}
//			if(count==2) {
//				System.out.println(a[i]);
//			}
//		}
//	}
//	a=remove(a,2);
//	for (int i = 0; i < a.length; i++) {
//		System.out.println(a[i]);
//	}
	
//	int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
//	int sum=0;
//	for (int i = 0; i < a.length; i++) {
//		
//		for (int j = 0; j < a[i].length; j++) {
//			if(i==j || i+j==a.length-1) {
//				sum=sum+a[i][j];
//			}
//			
//		}
//		
//	}
//	System.out.println(sum);
//	int[] a= {100,11,2,13,4,5,25,34,10};
//	int large=a[0];
//	int slarge=Integer.MAX_VALUE;
//	int tlarge=Integer.MAX_VALUE;
//	for (int i = 0; i < a.length; i++) {
//		if(a[i]<large) {
//			tlarge=slarge;
//			slarge=large;
//			large=a[i];
//		}else if(a[i]<slarge && a[i]!=large){
//			tlarge=slarge;
//		 	slarge=a[i];
//		}else if(a[i]<tlarge && a[i]!=slarge && a[i]!=large) {
//			tlarge=a[i];
//		}
//	}
//	System.out.println(tlarge);
//	int[][]a= {{1,2,3},{4,5,6},{7,8,9}};
//	for (int i = 0; i < a.length; i++) {
//		for (int j = 0; j < a[i].length; j++) {
//			System.out.print(a[j][i]);
//		}
//		System.out.println();
//	}
//	int[] a= {5,1,4,6,3,2};
//	int count=0;
//	for (int i = 0; i < a.length; i++) {
//		for (int j = i+1; j < a.length; j++) {
//			if(a[i]+a[j]==5) {
//				System.out.println(i+" "+j);
//				count++;
//				break;
//				
//			}
//			
//		}
//		if(count==1) {
//			break;
//		}
//		
//	}
//	Scanner s=new Scanner(System.in);
//	System.out.println("enter the size of outer array");
//	int n=s.nextInt();
//	int[] a=new int[n];
//	for (int i = 0; i < a.length; i++) {
//		a[i]=s.nextInt();
//	}
//	
//	for (int j = 0; j < a.length; j++) {
//		String binary="";
//		while(a[j]!=0) {
//			
//			int d=a[j]%2;
//			binary=d+binary;
//			a[j]=a[j]/2;
//	}
//		System.out.println(binary);
//	}
	
//	double sum=0;
//	for (int i = 0; i < a.length; i++) {
//		
//		//System.out.println(a[i]);
//		while(a[i]!=0) {
//			int d=a[i]%10;
//			sum=sum+d;
//			a[i]=a[i]/10;
//		}
//		
//	}
//	double avg=sum/n;
//	System.out.println(avg);
//	int count=0;
//	for (int j = 0; j < a.length; j++) {
//		if(a[j]==avg) {
//			count++;
//		}
//	}
//	System.out.println(count);
	
//	int[] a= {1,3,5,7,8,10};
//	for (int i : a) {
//		if(i%2!=0) {
//			System.out.println(i);
//		}
//		
//	}
//	
	
	
//	Scanner s=new Scanner(System.in);
//	System.out.println("enter the size of outer array");
//	int n=s.nextInt();
//	System.out.println("enter the size of inner array");
//	int m=s.nextInt();
//	int[][] a=new int[n][m];
//	for (int i = 0; i < n; i++) {
//		for (int j = 0; j < a[i].length; j++) {
//			a[i][j]=s.nextInt();
//		}
//	}
//	for (int i = 0; i < n; i++) {
//		int sum=0;
//		for (int j = 0; j <a[i].length; j++) {
//		sum=sum+a[i][j];
//		}
//		System.out.println(sum);
//	}
	//int[][] a
//	int[][] a= {{1,2,3},{4,5,6},{7,8,9}};
//	for (int i = 0; i < a.length; i++) {
//		for (int j = 0; j < a.length; j++) {
//			System.out.print(a[i][j]);
//		}
//		System.out.println();
//	}
//	int[] a= {0,-1,2,-3,1};
//	for (int i = 0; i < a.length; i++) {
//		for (int j = i+1; j < a.length; j++) {
//			for (int k = j+1; k < a.length; k++) {
//				if(a[i]+a[j]+a[k]==0) {
//					System.out.println(a[i]+" "+a[j]+" "+a[k]);
//				}
//			}
//		}
//	}
	
	//MU1M2B3A4I  6MUMBAI10
//String s="nan";
//String a="";
//for (int i = 0; i < s.length(); i++) {
//	a=s.charAt(i)+a;
//	
//	
//}
//if(s.equals(a)) {
//	System.out.println("palin");	
//}else {
//	System.out.println("not palin");
//}

//String h=s.toLowerCase();
//int count=0;
//for (int i = 0; i < h.length(); i++) {
//	char c=h.charAt(i);
//	if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
//		count++;
//	}
//}
//System.out.println(count);
//String[] b=s.split(" ");
//
//for (int i = 0; i < b.length; i++) {
//	int x=i%3;
//	if(x==0) {
//		char[] ch=b[i].toCharArray();
//		//System.out.println(ch[0]);
//		for (int j = 0; j < ch.length; j++) {
//			if(ch[j]=='a'||ch[j]=='e'||ch[j]=='o'||ch[j]=='u'|| ch[j]=='i') {
//				ch[j]='%';
//			}
//		}
//		b[i]=new String(ch);
//		
//		
//	}else if(x==1) {
//		char[] ch=b[i].toCharArray();
//		
//		for (int j = 0; j < ch.length; j++) {
//			if(!(ch[j]=='a'||ch[j]=='e'||ch[j]=='o'||ch[j]=='u'|| ch[j]=='i')) {
//				ch[j]='#';
//			}
//		}
//		b[i]=new String(ch);
//	}else if(x==2) {
//		b[i]=b[i].toUpperCase();
//	}
//	System.out.print(b[i]+" ");
//}


//for(int i=0;i<c.length;i++) {
//	boolean isunique=true;
//	for (int j = 0; j < c.length; j++) {
//		if(j!=i && c[j]==c[i]) {
//			isunique=false;
//			break;
//			
//		}
//	}
//	if(isunique) {
//		System.out.println(i+1);
//		break;
//	}
//		
//}
//s=new String(c);
//System.out.println(c); 
		
	 
//	String b="";
//	int sum=0;
//	for (int i = 0; i < s.length(); i++) {
//		char c=s.charAt(i);
//		
//		if(c>='A' && c<='Z') {
//			b=b+c;
//		}
//		if(c>='0' && c<='9') {
//			sum=sum+(c-'0');
//		}
//		
//	}
	
	//System.out.println(b.length()+b+sum);
//	String s="Insha sufyan mulla";
//	String[] b=s.split(" ");
//	for (int i = 0; i < b.length; i++) {
//		char[] c=b[i].toCharArray();
//		for(int j = 0; j < c.length; j++)
//			if(j==0 && c[j]>='a' && c[j]<='z') {
//				c[j]=(char)(c[j]-32);
//			}
//		String r=new String(c);
//		System.out.println(r);
//		
//	}
	
//	String s="my name is insha";
//	String[] a=s.split(" ");	
//	for(int i=0;i<a.length;i++) {
//		char[] c=a[i].toCharArray();
//		if(c[0]>='a' && c[0]<='z') {
//			c[0]=(char) (c[0]-32);
//			
//		}
//		a[i]=new String(c);
//		System.out.print(a[i]+" ");
//	}
	
//	char[] c=s.toCharArray();
//	c[0]=(char)(c[0]-32);
//	s=new String(c);
//	System.out.println(s);
//	for (int i = 0; i < s.length(); i++) {
//		char c= s.charAt(i);
//		if(!(c>='a' && c<='z') && !(c>='A' && c<='Z') && !(c>='0' && c<='9') && c!=' ') {
//		count++;
//	}
//	int count=0;
//	for (int i = 0; i < s.length(); i++) {
//		char c= s.charAt(i);
//		if(!(c>='a' && c<='z') && !(c>='A' && c<='Z') && !(c>='0' && c<='9') && c!=' ') {
//		count++;
//	}
//		
//	}
//	System.out.println(count);
//	LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
//	for (int i = 0; i < s.length(); i++) {
//		char c= s.charAt(i);
//		if(map.containsKey(c)) {
//			int count=map.get(c);
//			map.put(c, count+1);
//			
//		}else {
//		map.put(c, 1);}
//	}
//	System.out.println(map);
//	String s="abcdefghijklmnopqrstuvwxyzHello@123499";
//	s=s.toLowerCase();
//	Set<Character> set=new TreeSet<>();
//	
//	
//	for (int i = 0; i < s.length(); i++) {
//		char c= s.charAt(i);
//		if(c>='a' && c<='z') {
//			set.add(c);
//		}
//	}
//	if(set.size()==26) {
//		System.out.println("total");
//	}
//	else {
//		System.out.println("less");
//	}
	
	
	
//	double upper=0.0;double lower=0.0;double special=0.0;double digit=0.0;
//	for (int i = 0; i < s.length(); i++) {
//		char c=s.charAt(i);
//		
//		if(c>='a'&&c<='z') {
//			lower++;
//		}else if(c>='A'&&c<='Z') {
//		  upper++;
//		}
//		else if(c>='0'&&c<='9') {
//			digit++;
//		}
//		else {
//			special++;
//		}
//	}
//	System.out.println(upper/s.length()*100);
//	System.out.println(lower/s.length()*100);
//	System.out.println(digit/s.length()*100);
//	System.out.println(special/s.length()*100);
//	
	
	
	
//	String s="my name is insha";
//	String[] b=s.split(" ");
//	//System.out.println("my name");
//	for (int i = 0; i < b.length; i++) {
//		String r="";
//		for(int j=b[i].length()-1;j>=0;j--) {
//			r=r+b[i].charAt(j);
//		}
//		System.out.print(r+" ");
//		
//		
//	}
	//System.out.println(r);
	
	
	
	
//	String[] s= {"ityghjklkhuytt","sufyan","ab","siiijij"};
//	String small=s[0];
//	for (int i = 1; i < s.length; i++) {
//		if(s[i].length()<small.length()) {
//			small=s[i];
//		}
//	}
//	System.out.println(small);
	
	
	
	
	
//	String s="STYSOPSOQ";
//	String original="";
//	int n=s.length()/3;
//	for (int i = 1; i <= n; i++) {
//		original="SOS"+original;
//	}
//	System.out.println(original);
//	int count=0;
//	for (int i = 0; i < s.length(); i++) {
//		if(s.charAt(i)!=original.charAt(i)) {
//			count++;
//		}
//		
//	}
	//System.out.println(count);
//	String[] b=s.split(" ");
//	for(int i=b.length-1;i>=0;i--) {
//		System.out.print(b[i]+" ");
//	}
//	for(int i=0;i<b.length;i++) {
//		System.out.print(b[i]+" ");
//	}
//	Scanner s=new Scanner(System.in);
//	String a=new String("a@1234");
//	String b=new String("a@1234");
//	System.out.println(a==b);
//	String rev="";
//	for(int i=a.length()-1;i>=0;i--) {
//		rev=rev+a.charAt(i);
//	}
//	System.out.println(rev);
//	if(a.length()>=8) {
//		boolean upper=false,lower=false,special=false,digit=false;
//		
//		for(int i=0;i<a.length();i++) {
//			char c=a.charAt(i);
//			if(c>='a'&&c<='z') {
//				lower=true;
//			}else if(c>='A'&&c<='Z') {
//				upper=true;
//			}if(c>='0'&&c<='9') {
//				digit=true;
//			}else {
//				special=true;
//			}
//		}
//		if(upper&&lower&&digit&&special) {
//			System.out.println("strong");
//		}
//		else {
//			System.out.println("weak");
//		}
//	}
//	else {
//		System.out.println("not a strong password");
//	}
//	String a="insha";
//	String b="mulla";
//	a=a+b;
//	b=a.substring(0,a.length()-b.length());
//	System.out.println(b);
//	a=a.substring(b.length());
//	System.out.println(a);
//	
	
//	String[] s= {"apple","mango","grapes"};
//	for()
//	
	
//	String a="{[(())]}";
//	Stack<Character> stack=new Stack<>();
//	for (int i = 0; i < a.length(); i++) {
//		if(a.charAt(i)=='{'||a.charAt(i)=='['||a.charAt(i)=='(') {
//			stack.push(a.charAt(i));
//			continue;
//		}
//		char p=stack.pop();
//		switch(p) {
//		case '{':if(a.charAt(i)==']'||a.charAt(i)==')') {
//			System.out.println("unbalanced");
//			return;
//		}
//		break;
//		case '[':if(a.charAt(i)=='}'||a.charAt(i)==')') {
//			System.out.println("unbalanced");
//			return;
//		}
//		break;
//		case '(':if(a.charAt(i)==']'||a.charAt(i)=='}') {
//			System.out.println("unbalanced");
//			return;
//		}
//		break;
//		}
//		
//		
//}
//	if(stack.isEmpty()) {
//		System.out.println("balanced");
//    }
//	else {
//		System.out.println("not balanced");
//	}
	
	
//	String a="ate";
//	String b="eas";
//	if(a.length()==b.length()) {
//		char[] c1=a.toCharArray();
//		char[] c2=b.toCharArray();
//		Arrays.sort(c1);
//		Arrays.sort(c2);
//		boolean isanagram=true;
//		for(int i=0;i<c1.length;i++) {
//			if(c1[i]!=c2[i]) {
//				isanagram=false;
//			}
//		}
//		if(isanagram) {
//			System.out.println("anagram");
//		}else
//		{
//			System.out.println("not an anagram");
//		}
//	}else
//	{
//		System.out.println("not an anagram");
//	}
//	System.out.println("Enter the size of array");
//	int n=s.nextInt();
//	
//	String binary="";
//	while(n!=0) {
//		int d=n%16;
//		if(d>9) {
//			binary=(char)(87+d)+binary;
//		}
//		else {
//		binary=d+binary;
//		}
//		n=n/16;
//	}
	//System.out.println(binary);
//	int[] a=new int[n];
//	for(int i=0;i<n;i++) {
//		System.out.println("Enter the value at index"+i);
//		a[i]=s.nextInt();
//	}
//	int large=a[0],slarge=0;
//	for(int i=0;i<n;i++) {
//		if(a[i]>large) {
//			slarge=large;
//			large=a[i];
//		}
//		else if(a[i]>slarge && a[i]!=large) {
//			slarge=a[i];
//		}
//	}
//	System.out.println(large);
//	System.out.println(slarge);
//	int min=a[0],smin=Integer.MAX_VALUE,tmin=Integer.MAX_VALUE;
//	for(int i=0;i<a.length;i++) {
//		if(a[i]<min) {
//			tmin=smin;
//			smin=min;
//			min=a[i];
//		}
//		else if(a[i]<smin && a[i]!=min) {
//			tmin=smin;
//			smin=a[i];
//		}
//		else if(a[i]<tmin && a[i]!=min && a[i]!=smin )
//		{
//			tmin=a[i];
//		}
//	}
//	System.out.println(min+""+smin+" "+tmin);
//	int target=5;
//	for(int i=0;i<n;i++) {
//		for(int j=i+1;j<n;j++) {
//			if(a[i]+a[j]==target) {
//				System.out.println(i+" "+j);
//			}
//		}
//	}
//	for(int i=0;i<n;i++) {
//		int rev=0;
//		while(a[i]!=0) {
//			int d=a[i]%10;
//			rev=rev*10+d;
//			a[i]=a[i]/10;
//		}
//		a[i]=rev;
//	}
//	for(int i=0;i<n;i++) {
//		System.out.println(a[i]);
//		
//	}
//	int index=2;
//	a=remove(a,index);
//	for(int i=0;i<a.length;i++) {
//		System.out.println(a[i]);
//	}
//	for(int i=0;i<n;i++) {
//		int rev=0;
//		while(a[i]!=0) {
////			
//			int d=a[i]%10;
//			rev=rev*10+d;
//			a[i]=a[i]/10;
//			
//		}
//		System.out.println(rev);
//	}
	
}
//	public static int[] remove(int[] a,int index)
//	{ 
//		if(index<0 || index>a.length-1) {
//			System.out.println("not valid index");
//		return a;
//		}
//		else{
//		int[] b=new int[a.length-1];
//		
//		for(int i=0;i<b.length;i++) {
//			if(i<index) {
//				b[i]=a[i];
//			}
//			else {
//				b[i]=a[i+1];
//			}
//		}
//	return b;
//		}
	//}
//	for(int i=0;i<n;i++) {
//		
//		if(isPrime(a[i])) {
//			System.out.println(a[i]);
//		}
//	}
//	double  sum=0.0;
//	for(int i=0;i<n;i++) {
//		sum=sum+a[i];
//	}
//	double avg=sum/n;
//    int count=0;
//    for(int i=0;i<n;i++) {
//		if(a[i]==avg) {
//			count++;
//		}
//	}
//    System.out.println(count);
//	
	
//	for(int i=0;i<n;i++) {
//		String binary="";
//		while(a[i]!=0) {
//			
//			int d=a[i]%2;
//			binary=d+binary;
//			a[i]=a[i]/2;
//			
//		}
//		System.out.println(binary);
//	
//	}
//	for(int i=0;i<n;i++) {
//		int sum=0;
//		while(a[i]!=0) {
//		
//			int d=a[i]%10;
//			sum=sum+d;
//			a[i]=a[i]/10;
//			
//		}
//		System.out.println(sum);
//	}
//	int large=a[0];
//	
//	for(int i=0;i<n;i++) {
//		if(a[i]>large) {
//			large=a[i];
//		}
//	}
//	System.out.println(large);
//for(int i=0;i<n;i++) {
//	boolean isLeader=true;
//	for(int j=i+1;j<n;j++) {
//		if(a[i]<a[j]) {
//			isLeader=false;
//		}
//	}
//	if(isLeader)
//	{
//	System.out.println(a[i]);
//	}
//}
//	int sumArr=0;
//	for(int i=0;i<n;i++) {
//		sumArr=sumArr+a[i];
//	}
//	int sum=n*(n+1)/2;
//	int missing=sum-sumArr;
//	System.out.println("Missing value"+missing);
//	

//public static boolean isPrime(int x) {
//	int count=0;
//	for(int i=1;i<=x;i++) {
//		if(x%i==0) {
//			count++;
//		}
//	}
//
//		
//	return count==2?true:false;
//}


