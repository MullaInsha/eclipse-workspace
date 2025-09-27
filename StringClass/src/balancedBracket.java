import java.util.Stack;

public class balancedBracket {
public static void main(String[] args) {
	String s="{}()";
	Stack<Character> stack=new Stack<>();
	for (int i = 0; i < s.length(); i++) {
		if(s.charAt(i)=='{' ||s.charAt(i)=='(' ||s.charAt(i)=='[') {
			stack.push(s.charAt(i));
			continue;
		}else if(stack.isEmpty()) {
			System.out.println("unbalanced");
			return;
		}
		char pop=stack.pop();
		switch(pop) {
		case '{':if(s.charAt(i)==']'|| s.charAt(i)==')') {
			System.out.println("unbalanced");
			return;
		}
		break;
		case '(':if(s.charAt(i)==']'|| s.charAt(i)=='}') {
			System.out.println("unbalanced");
			return;
		}
		break;
		case '[':if(s.charAt(i)=='}'|| s.charAt(i)==')') {
			System.out.println("unbalanced");
			return;
		}	
		break;
		}	
		
	}
	if(stack.isEmpty()) {
		System.out.println("Balanced");
	}else {
		System.out.println("unbalanced");
	}
}
}
