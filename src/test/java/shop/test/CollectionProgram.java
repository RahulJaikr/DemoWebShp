package shop.test;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

public class CollectionProgram 
{
	
	
	@Test
	public void checkCOllection()
	{
		  Map<Integer, String> map = new HashMap<>();

	        // put() – add elements
	        map.put(1, "Rahul");
	        map.put(2, "Saurabh");
	        map.put(3, "Rohan");
	        
	     System.out.println(map.get(1)); 
	     System.out.println( map.get("Rohan"));//it use to get value
	     System.out.println(map.containsKey(3));
	     System.out.println(map.containsValue("Rohan"));
	     
	     System.out.println(map.size());
	     System.out.println(map.isEmpty());
	    
	}
	
	
	
	
	@Test
	    public  void main2() 
	    
	    {
	        Map<String, Integer> marks = new HashMap<>();
	        marks.put("Rahul", 90);
	        marks.put("Saurabh", 85);
	        marks.put("Amit", 95);
	
	        
	        for(String s : marks.keySet())
	        {
	      // 	System.out.println(s + " is it the different "+ marks.get(s));
	        }
	        
	        
	        for(Map.Entry<String, Integer> e:marks.entrySet())
	        {
	        	System.out.println  (  	e.getKey() +" ====>  "+e.getValue());
	        }
	
	    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
