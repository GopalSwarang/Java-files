package exception_handling;

public class WithoutExceptionhandler {

	public static void main(String[] args) {
		//A program that accepts 3 no. cmd line arguments and prints their addition
		
		int x=Integer.parseInt(args[0]);
		int y=Integer.parseInt(args[1]);
		int result=x+y;
		System.out.println(result);

	}

}
