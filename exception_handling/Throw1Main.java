package exception_handling;

public class Throw1Main {
	private static int getDivision(int x, int y) {
		if(y == 0) {
			String errorMessage=
					"Unable to divide as Denomiter is 0";
			RuntimeException rx= new RuntimeException(errorMessage);
			throw rx;
		}
		return x/y;
	}

	public static void main(String[] args) {
		try {
		System.out.println(getDivision(100, 0));
	}
		catch(RuntimeException runtimeEx) {
			String errMsg=runtimeEx.getMessage();
			System.out.println(errMsg);
		}
	}
}
