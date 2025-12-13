package shop.test;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class ExceptionTest 
{
	
	
	
	 public int testMethod() {
	        try {
	            return 10;
	        } finally {
	            return 20;
	        }
	    }

	    @Test
	    public void runTest() {
	        int result = testMethod();
	        System.out.println("Result = " + result);  // will print 20
	    }
	    
	    @Test
	    public void validateAge(int age)throws InvalidAgeException
	    {
	    	if (age>18)
	    	{
	    		throw new InvalidAgeException ("U can vote ");
	    	}
	    	else
	    	{
	    		System.out.println	("you are 18 plus u can vote"+age);
	    	}
	    }
	    
	    @Test
	    public void execture() throws InvalidAgeException
	    {
	    	validateAge(26);
	    }
	    
	    
	   
	    public void checkFarmeWorkExcpetion(WebElement ele)
	    {
	    	
	    	if(ele == null)
	    	{
	    		throw new FrameWorkException("Element is null, cannot click");
	    	}
	    	
	   
	    }
	    @Test
	    public void callerMethod()
	    {
	    	checkFarmeWorkExcpetion(null);
	    }
	    
	    public class Demo {
	        static void a() {
	            int x = 10 / 0;  // ArithmeticException
	        }

	        static void b() {
	            a();
	        }

	        @Test
	        public  void mainMethod ()
	        {
	            
	                b();
	                try 
	                {
	                	System.out.println("Not handleing");
	                }
	            
	        catch (Exception e) {
	                System.out.println("Handled: " + e);
	            }
	        }
	    }

	    @Test
	    public void program()
	    {
	    	try {
	    	    int a = 10 / 0;  // ArithmeticException
	    	} 
	    	catch (ArithmeticException e) {
	    	    System.out.println("In catch block");
	    	    String s = null;
	    	    s.length();      // ❌ This throws NullPointerException
	    	}

	    }
	    
	    
}
