//if 8 is greater from all the other elemnet of array then 8 is leader
package program;

public class LeaderArray {
public static void main(String[] args) {
	int[] a= {8,7,4,3,5,2};
	
	for(int i=0;i<a.length;i++) {
		boolean leader=true;
		for(int j=i+1;j<a.length;j++) {
			if(a[i]<a[j]) {
				leader=false;
			}
			
		}
		if(leader)
		{
		System.out.println(a[i]);
		}
	}

}
}
