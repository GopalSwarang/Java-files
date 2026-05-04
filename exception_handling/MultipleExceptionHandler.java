package exception_handling;

public class MultipleExceptionHandler {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int x=Integer.parseInt(args[0]);
			int y=Integer.parseInt(args[1]);
			int result=x/y;               
			System.out.println(result);
		}
		catch(ArrayIndexOutOfBoundsException ex){
			System.out.println("Enter atleast two Numbers ");
		}
		catch(ArithmeticException ex){
			System.out.println("Enter second number non-zero ");
		}
		
		

		
	}

}
