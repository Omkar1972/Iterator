import java.util.ArrayList;
import java.util.Iterator;

public class Test {

	public static void main(String[] args) {
		
		ArrayList<String> al=new ArrayList<String>();
		
		al.add("Omkar");
		al.add("Rohit");
		al.add("Rahul");
		al.add("Kausab");
		
		Iterator i=al.iterator();
		
		System.out.println("Names :- ");
		
		while(i.hasNext())
		{
			System.out.println(i.next() + " ");
			
		}
			
		System.out.println();

	}

}
