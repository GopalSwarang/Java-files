package exception_handling;

import java.lang.reflect.Method;

public class ThrowMain {
	private static void methodA() throws Exception{
		//may throw an exception: Exception but not willing to handle it;
		//rather its caller must handle it;
		 
		
	}
	private static void methodB() {
		//Invoking methodA()
		
			try {
				methodA();
			} catch (Exception ex) {
				
			}
	}
	private static void methodC() throws Exception{
	
		
	}
	
	private static void methodD() throws ArithmeticException {
		
	}

	public static void main(String[] args) {
		
		methodB();
		try {
			methodC();
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		
		methodD();
		//Since this method throw an ArithmeticException that is 
		//an UNCHECKED exception, throws does not create any impact.

		
	}

}
 