
import java.util.TreeMap;

public class IntegerToRoman {
	 static TreeMap<Integer, String> map = new TreeMap<>();

    

    public static String toRoman(int number) {
        int m= map.floorKey(number);
        if (number == m) {
            return map.get(number);
        }
        return map.get(m) + toRoman(number - m);
    }

    public static void main(String[] args) {
    	 map.put(1000, "M");
         map.put(900, "CM");
         map.put(500, "D");
         map.put(400, "CD");
         map.put(100, "C");
         map.put(90, "XC");
         map.put(50, "L");
         map.put(40, "XL"); 
         map.put(10, "X");
         map.put(9, "IX");
         map.put(5, "V");
         map.put(4, "IV");
         map.put(1, "I");
        int number = 12;
        System.out.println("The Roman numeral for " + number + " is " + toRoman(number));
    }
}

