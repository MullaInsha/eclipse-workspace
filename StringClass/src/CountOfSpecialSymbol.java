
public class CountOfSpecialSymbol {
	public static void main(String[] args) {
		String s = "aa abc@ sAZad$ hsagd^";
		int count = 0; //count = miss
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (!(ch>='a'&&ch<='z') && !(ch>='A'&&ch<='Z') && !(ch>='0'&&ch<='9') 
					&& ch!=' ' ) {
				count++;
			}
		}
          System.out.println(count);
	}
}
