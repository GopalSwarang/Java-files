package exception_handling;

public class UserDefinedExceptionMain {

	public static void main(String[] args) {
		Account acc=new Account(1023, "Karthik", 65000);
		System.out.println(acc);
		acc.deposit(15000);
		System.out.println(acc);
		
		try {
			acc.withdraw(123500);
		}
		catch (InsufficientBalanceException e) {
			String errMsg=e.getMessage();
			System.out.println(errMsg);
			
		}
		System.out.println(acc);
	}

}
