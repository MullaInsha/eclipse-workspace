//First unique
import java.util.LinkedHashMap;
import java.util.Map.Entry;
public class MapStatistics {
private static Entry<Character, Integer> e;

public static void main(String[] args) {
	String s="statistics";
//	for (int i = 0; i < s.length(); i++) {
//		boolean isunique=true;
//		for (int j = i+1; j < s.length(); j++) {
//			//System.out.println(s.charAt(i)==s.charAt(j));
//			if(s.charAt(i)==s.charAt(j))
//			{
//				isunique=false;
//				break;
//			}
//		}
//			if(isunique){
//				System.out.println(i+1);
//				break;
//			}
//		}
//	String s = "statistics";
//    for(int i=0;i<s.length();i++) {
//    	boolean isunique=true;
//    	for(int j=0;j<s.length();j++) {
//    		char ch=s.charAt(i);
//    		if(j!=i && ch==s.charAt(j))
//    		{
//    			isunique=false;
//    			break;
//    		}
//    	}
//    	if(isunique) {
//    		System.out.println(i+1);
//    		break;
//    	}
//    }
//	LinkedHashMap<Character,Integer> map=new LinkedHashMap<> ();
//	for(int i=0;i<s.length();i++) {
//		char ch=s.charAt(i);
//		if(map.containsKey(ch)) {
//			int count=map.get(ch);
//			map.put(ch,count+1);
//			
//		}
//		else {
//		map.put(ch,1);
//		}
//		
//	}
//	System.out.println(map);
	int index=-1;
	boolean[] b=new boolean[s.length()];
	for(int i=0;i<s.length();i++) {
		if(b[i]==false) {
			int count=1;
			for(int j=i+1;j<s.length();j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
					b[j]=true;
				}
			}
			if(count==1) {
				index=i+1;
				break;
			}
		}
	}
	System.out.println(index);
	
	
	
	
	
}
}
