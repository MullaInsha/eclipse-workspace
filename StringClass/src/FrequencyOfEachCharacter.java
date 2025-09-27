import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class FrequencyOfEachCharacter {
	public static void main(String[] args) {
	      String s = "elephant";
	      LinkedHashMap<Character, Integer> map = new LinkedHashMap<> ();
	      
	      for (int i=0; i<s.length(); i++ ) {
	    	  char ch = s.charAt(i);
	    	  if (map.containsKey(ch)) {
	    		 int count = map.get(ch);
	    		 map.put(ch, count + 1);
	    	  } else {
	    		  map.put(ch, 1);
	    	  }
	      }
	      System.out.println(map);
		
	 TreeMap<Character, Integer> sortedMap = new TreeMap<>(map);

     // Print the sorted map
     for (Map.Entry<Character, Integer> entry : map.entrySet()) {
         System.out.print(entry.getKey() + "" + entry.getValue() + " ");
     }
}}
