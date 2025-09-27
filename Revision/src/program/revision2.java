package program;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
//0 1 2 3
//0 1 3
public class revision2 {
	
//	public static int[] remove(int[] a,int index) {
//		int[] b=new int[a.length-1];
//		for (int i = 0; i < b.length; i++) {
//			if(i<index) {
//				b[i]=a[i];
//			}
//			else {
//				b[i]=a[i+1];
//			}
//		}
//		return b;
//	}
//	public static int count(String s) {
//		if(s.contains("hi"))
//		{return 1+count(s.substring(s.indexOf("hi")+2));}
//		else {
//			return 0;
//		}
//	}
	public static void main(String[] args) {
		String s="my name is insha";
		String[] b=s.split(" ");
		for (int i = 0; i < b.length; i++) {
			char[] c=b[i].toCharArray();
			for (int j = 0; j < c.length; j++) {
				c[0]=(char) (c[0]-32);
				
			
		}
			b[i]=new String(c);
			System.out.println(b[i]);}
		
//		String s="my name is insha";
//		String[] a=s.split(" ");	
//		for(int i=0;i<a.length;i++) {
//			char[] c=a[i].toCharArray();
//			if(c[0]>='a' && c[0]<='z') {
//				c[0]=(char) (c[0]-32);
//				
//			}
//			a[i]=new String(c);
//			System.out.print(a[i]+" ");
//			
	
		
//		String a="Insha";
//		String x=a.toUpperCase();
//		String o="";
//		for (int i = 0; i < x.length(); i++) {
//			o=o+(char)(x.charAt(i)+32);
//		}
//		System.out.println(o);
//		String s="xxhixxhixxxxhixxhixhi";
//		System.out.println(count(s));
//		String s="XC";
//		s=s.replace("IV", "IIII");
//		s=s.replace("IX", "VIIII");
//		s=s.replace("XL", "XXXX");
//		s=s.replace("XC", "LXXXX");
//		s=s.replace("CD", "CCCC");
//		s=s.replace("CM", "DCCCC");
//		Map<Character,Integer>map=new HashMap<>();
//		map.put('I',1);
//		map.put('V',5);
//		map.put('X',10);
//		map.put('L',50);
//		map.put('C',100);
//		map.put('D',500);
//		map.put('M',1000);
//		int sum=0;
//		for (int i = 0; i < s.length(); i++) {
//			sum=sum+map.get(s.charAt(i));
//		}
//		System.out.println(sum);
//		String s1="SOSSPSSQS";
//		String o="";
//		int p=s1.length()/3;
//		for (int i = 0; i < p; i++) {
//			o=o+"SOS";
//		}
//		System.out.println(s1);
//		System.out.println(o);
//		int count=0;
//		for (int i = 0; i < s1.length(); i++) {
//			if(s1.charAt(i)!=o.charAt(i)) {
//				count++;
//			}
//		}
//		System.out.println(count);
//		String[] s= {"apple","watermelon","kiwi","banana"};
//		String small=s[0];
//		for (int i = 0; i < s.length; i++) {
//			if(s[i].length()<small.length())
//			{
//				small=s[i];
//			}
//		}
//		System.out.println(small);
		
		
		
//		
//		String a="cat";
//		String b="insha";
//		a=a+b;
//		b=a.substring(0,3);
//		a=a.substring(3);
//		System.out.println(a);
//		System.out.println(b);
//		char[] c=a.toCharArray();
//		char[] d=b.toCharArray();
//		if(a.length()==b.length()) {
//			for (int i = 0; i < c.length; i++) {
//				boolean isfound=true;
//				for (int j = 0; j < d.length; j++) {
//					if(c[i]!=d[j]) {
//						isfound=false;
//					}
//					
//				}
//				
//			}
//			
//			
//		}
//		else {
//			System.out.println("not an anagram");
//		}
//		int[] a= {20,220,340};
//		int index=1;
//		a=remove(a,index);
//		for (int i = 0; i < a.length; i++) {
//			System.out.println(a[i]);
//		}
//		for (int i = 0; i < a.length; i++) {
//			int rev=0;
//			while(a[i]!=0) {
//				int x=a[i]%10;
//				rev=rev*10+x;
//				a[i]=a[i]/10;
//			}
//			a[i]=rev;
//			System.out.println(a[i]);
//		}
//		for(int i=0;i<a.length;i++) {
//			int rev=0;
//			while(a[i]!=0)
//			{
//				int d=a[i]%10;
//				rev=rev*10+d;
//				a[i]=a[i]/10;
//			}
//			a[i]=rev;
//		    System.out.println("reverse value"+a[i]); 
//		}
		
//		char[] b= {'i','n','s','h','a'};
//		for (int i = 0; i < b.length; i++) {
//			for (int j = 0; j < b.length-1; j++) {
//				if(b[j]<b[j+1]) {
//					char a=b[j+1];
//					b[j+1]=b[j];
//					b[j]=a;
//				}
//			}
//		}
//		for (int i = 0; i < b.length; i++) {
//			System.out.println(b[i]);
//		}
//		int[] a= {10,9,6,8,4};
//		int count=5;
//		for (int i = 0; i < a.length; i++) {
//			if(a[i]==7) {
//				System.out.println(i);
//				count=1;
//			}
//		}
//		if(count==a.length) {
//			System.out.println("not present");
//		}
		
//		for (int i = 0; i < a.length; i++) {
//			int count=0;
//			int leader=a[i];
//			for (int j = i+1; j < a.length; j++) {
//				if(a[j]>a[i]) {
//					break;
//				}else {
//					count++;
//					
//			}
//			}
//			
//			if(count==a.length - i - 1) {
//				System.out.println(a[i]);
//			}
//		  
//					
//					
//					
//				
//	}
			}
}
//	public static void main(String[] args) {
//		int[] a= {10,9,8,7};
////		int small=a[0];
//		
//	for (int i = 0; i < a.length; i++) {
//		int leader=a[i];
//		for (int j = 0; j < a.length; j++) {
//			if(a[j]>a[i]) {
//				continue;
//			}else {
//				System.out.println(a[i]);
//		}
//		}
//				
//				
//				
//				
//			}
//		}
//	

//		Arrays.sort(a);
//		//[8,9,10,11]
//		int small=0;
//		int large=a.length-1;
//		int target=9;
//		int mid=(small+large)/2;;
//		while(small<=large) {
//			
//		if(a[mid]==target) {
//			System.out.println(mid);
//			break;
//		}else if(a[mid]>target){
//			large=mid;
//			mid=(small+large)/2;
//			
//			
//		}else if(a[mid]<target) {
//			small=mid;
//			mid=(small+large)/2;
//			
//		}
		
	
//		int large=a[0],slarge=0,tlarge=0;
//		for (int i = 0; i < a.length; i++) {
//			if(a[i]>large) {
//				tlarge=slarge;
//				slarge=large;
//				
//				large=a[i];
//			}
//			
//			else if(a[i]>slarge && a[i]!=large) {
//				
//				tlarge=slarge;
//				slarge=a[i];
//				
//			}
//			else if(a[i]>tlarge && a[i]!=large && a[i]!=slarge) {
//				tlarge=a[i];
//			}
//		}
//		
//		System.out.println(large+" "+slarge+" "+tlarge);
//		
//		int[] a= {10,9,8};
//		int large=a[0],slarge=Integer.MAX_VALUE,tlarge=Integer.MAX_VALUE;
//		for (int i = 0; i < a.length; i++) {
//			if(a[i]<large) {
//				tlarge=slarge;
//				slarge=large;
//				
//				large=a[i];
//			}
//			
//			else if(a[i]<slarge && a[i]!=large) {
//				
//				tlarge=slarge;
//				slarge=a[i];
//				
//			}
//			else if(a[i]<tlarge && a[i]!=large && a[i]!=slarge) {
//				tlarge=a[i];
//			}
//		}
//		
//		System.out.println(large+" "+slarge+" "+tlarge);
//		
//		int[] a= {12,13};
//		
//		for (int i = 0; i < a.length; i++) {
//			String binary="";
//			while(a[i]!=0) {
//				int x=a[i]%2;
//				binary=x+binary;
//				a[i]=a[i]/2;
//				
//				
//			}
//			System.out.println(binary);
//		}
//		Scanner s=new Scanner(System.in);
//		int outer=s.nextInt();
//		int inner=s.nextInt();
//		int[][] a=new int[outer][inner];
//		for (int i = 0; i < a.length; i++) {
//			for (int j = 0; j < a[i].length; j++) {
//				a[i][j]=s.nextInt();
//			}
//		}
//		for (int i = 0; i < a.length; i++) {
//			for (int j = 0; j < a[i].length; j++) {
//				System.out.println(	a[i][j]);
//			
//			}
//		}
//		int[] a= {0,-1,2,-3,1};
//		for (int i = 0; i < a.length; i++) {
//			for (int j = i+1; j < a.length; j++) {
//				for (int j2 = i+2; j2 < a.length; j2++) {
//					if(a[i]+a[j]+a[j2]==0) {
//						System.out.println(a[i]+" "+a[j]+" "+a[j2]);
//					}
//				}
//			}
//		}
//		
		//int[][] a= {{1,5,7},{3,4,5}};
//		for (int i = 0; i < a.length; i++) {
//			for (int j = 0; j < a[i].length; j++) {
//				System.out.print(a[j][i]);
//			}
//			System.out.println();
//		}
//		System.out.println(a.length);
//		System.out.println("transpose");
//		for(int i=0;i<a.length+1;i++) {
//			for(int j=0;j<a.length;j++) {
//				System.out.print(a[j][i]+" ");
//			}
//			System.out.println();
//		
		
		
		
//		int sum=0;
//		for (int i = 0; i < a.length; i++) {
//			sum=sum+a[i];
//		}
//		System.out.println(sum);
	
	
//	public static int test(int a) {
//		int sum=0;
//		while(a!=0) {
//			int x=a%10;
//			sum=sum+(x*x);
//			a=a/10;
//			
//		}
//		return sum;
//	}
//	public static void main(String[] args) {
//		int a=10;
//		String b="";
//		while(a!=0) {
//			int x=a%16;
//			if(x>9) {
//				b=(char)(x+55)+b;
//			}else {
//				b=x+b;
//			}
//			
//			a=a/16;
//		}
//		
//		System.out.println(b);
//		int a=5;
//		int fact=1;
//		
//		for (int i = 1; i <=5; i++) {
//			fact=a*i;
//			System.out.println(fact);
//		}
		
//		int a=0;
//		int b=1;
//		int c=0;
//		for (int i = 0; i < 10; i++) {
//			c=a+b;
//			System.out.println(c);
//			a=b;
//			b=c;
//			
//		}
//		System.out.println("start");
//		int n=100;
//		
//		if(n!=1 && n!=4) {
//			n=test(n);
//		}
//		if(n==1) {
//			System.out.println("happy number");
//		}
//		else {
//			System.out.println("not happy");
//		}
//		
//		int a=15;
//		int b=10;
//		int gcd=1;
//		for (int i = 1; i <=a; i++) {
//			
//			if(a%i==0 && b%i==0) {
//				gcd=i;
//							}
//		}
//		int lcm=(a*b)/gcd;
//		System.out.println(lcm);

//		int b=9;
//		int a=9*9;
//		int sum=0;
//		while(a!=0) {
//			int x=a%10;
//			sum=sum+x;
//			a=a/10;
//		}
//		System.out.println(b);
//		System.out.println(sum);
//		if(b==sum) {
//			System.out.println("neon");
//		}
//		else {
//			System.out.println("not neon");
//		}
//		int a=1124;
//		int d=1;
//	int sum=0;
//		while(a!=0) {
//			int x=a%2;
//			System.out.println(x);
//			if(x==1) {
//				sum++;
//			}
//		  
//				
//		
//			a=a/10;
//			
//		}
//		System.out.println(sum);
//		if(sum==d) {
//			System.out.println("spy");
//		}
//		else {
//			System.out.println("not spy");
//		}
//		System.out.println("ghj");
//		for (int i = 0; i < 100; i++) {
//			if(i!=0 && i!=1) {
//				int num=2;
//				for (int j = 2; j <= i/2; j++) {
//					if(i%j==0) {
//						num++;
//					}
//				}
//				if(num==2) {
//					System.out.println(i);
//				}
//			}
//		}
		
		
//		for (int i = 2000; i < 2024; i++) {
//			if(i%4==0 && i%100!=0 || i%400==0) {
//				System.out.println(i);
//			}
//		}
		
		
		
	

