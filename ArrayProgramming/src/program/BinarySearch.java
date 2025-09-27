package program;

import java.util.Arrays;

public class BinarySearch {
public static void main(String[] args) {
	int[] a={7,3,2,8,4};//2 
	Arrays.sort(a);
	int search=8;
	int low=0;
	int high=a.length-1;
	int mid=0;
	
	while(low<=high) {
		mid=(low+high)/2;
		if(a[mid]==search) {
			System.out.println(mid);
			break;
		}else if(a[mid]<search) {
			low=mid+1;
			
		}else {
			high=mid-1;
		}
	}

	if(low>high) {
		System.out.println("not");
	}
	
	
	
	
	
}
}
