//1. StringBuffer append(String s)
//
//It is used to append the specified string with this string. The append() method is overloaded Like append(char), append(boolean), append(int), append(float), append(double) etc.
//
//2. StringBuffer insert(int offset, String s)
//
//It is used to insert the specified string with this string at the specified position. The insert() method is overloaded like insert(int, char), insert(int, boolean), insert(int, int), insert(int, float), insert(int, double) etc.
//
//3. StringBuffer replace(int startIndex, int endIndex, String str)
//
//It is used to replace the string from speci fied startIndex and endIndex.
//
//StringBuffer delete(int startIndex, int endIndex)
//
//4. It is used to delete the string from specified startIndex and endIndex.
//
//5. StringBuffer reverse() It is used to reverse the string.
public class StringBufer {
public static void main(String[] args) {
	StringBuffer sb=new StringBuffer("python");
	System.out.println(sb);
	sb.append("Language");
	System.out.println(sb);
	sb.insert(6,"Programming");
	System.out.println(sb);
	sb.delete(6, 17);
	System.out.println(sb);
	sb.replace(0, 6,"java");
	System.out.println(sb);
	sb.reverse();
	System.out.println(sb);
}
}
