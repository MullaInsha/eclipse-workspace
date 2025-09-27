import java.util.ArrayList;

public class P3{
    public static void main(String[] args) {
        // Create an ArrayList to store characters
        ArrayList a = new ArrayList();

        // Manually add characters from 'A' to 'Z' to the ArrayList
        for(char c='Z';c>='A';c--)
        {
        	a.add(c);
        }
        

        // Print the ArrayList
        System.out.println("Characters from 'A' to 'Z' are:"+a);
        for(int i=a.size()-1;i>=0;i--)
        {
        	System.out.println(a.get(i));
        }
        //for(Object obj:a) {
        //	System.out.println(obj);
       // }
        
    }
}
