package CoreJava.Exception;

import java.util.ArrayList;
import java.util.Arrays;

public class Demo2 {

	public static void main(String[] args) {
		
		ArrayList arr=new ArrayList<>();
        arr.add( "java");
        arr.add("sql");
        arr.add("python");
        System.out.println(arr.get(0));
        arr.remove(2);
        arr.set(1, "Javascript");
        
        ArrayList arr2=new ArrayList(arr);
        System.out.println(arr2);
        System.out.println(arr.get(1));
        
        
	}

}
