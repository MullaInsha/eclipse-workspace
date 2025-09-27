package Food;
import java.util.*;
public class Food_Driver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Select one Option Below for Proceding.");
		
		System.out.println("1 . SignUp");
		System.out.println("2 . Login");
		System.out.println("3 . Guest Access");
		System.out.println("4 . Exit");
		
		Menu menuRef = new Menu();
		int choice = sc.nextInt();
		switch(choice) {
		case 1:{
			menuRef.signup();
			break;
		}
		case 2:{
			menuRef.login();
		}
		case 3:{
			System.out.println("Welcome");
			menuRef.resturant();
			System.exit(0);
		}
		case 4:{
			System.out.println("Thank you");
			System.exit(0);
		}
		default:
			System.err.println("Enter valid Input.");
			main(null);
		}
		menuRef.resturant();
	}
}
