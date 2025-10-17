import java.util.ArrayList;
import java.util.Iterator;

public class Test1 {

	public static void main(String[] args) {
		
		ArrayList<String> al= new ArrayList<String>();  
	    
        al.add("Delhi");  
        al.add("Mumbai");  
        al.add("Kolkata");  
        al.add("Chandigarh");  
        al.add("Noida");  
    
        // Iterator to iterate the cityNames  
        Iterator iterator =  al.iterator();  
    
        System.out.println("CityNames elements : ");  
    
        while (iterator.hasNext())  
            System.out.print(iterator.next() + " ");  
    
        System.out.println();  
		
		
	}

}
