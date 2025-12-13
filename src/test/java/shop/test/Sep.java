package shop.test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Sep
{

	
	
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
	
	public void loadConfig() throws FileNotFoundException {
	    FileInputStream fis = new FileInputStream("config.properties");
	}
	
	public void divide(int a, int b) throws RuntimeException {
	    if (b == 0) {
	        throw new RuntimeException("Cannot divide by zero");
	    }
	    System.out.println(a / b);
	}
    	public static void main(String [] args) throws FileNotFoundException
    	{
    		Sep s = new Sep();
    		s.divide(10,0);
    	}
    	
}
