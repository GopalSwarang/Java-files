package exception_handling;

public class WithExceptionhandler {

	public static void main(String[] args) {
		//A program that accepts 3 no. cmd line arguments and prints their addition
		try {
			int x=Integer.parseInt(args[0]);
			int y=Integer.parseInt(args[1]);
			int result=x+y;               
			System.out.println(result);
		}
		catch(ArrayIndexOutOfBoundsException ex){
			System.out.println("Enter atleast two Numbers ");
			
		}
		
		

	}

}
