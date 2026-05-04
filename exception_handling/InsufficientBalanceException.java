package exception_handling;


public class InsufficientBalanceException extends Exception{
	private float insufficientbalance;
	public InsufficientBalanceException(String errorMessage, float insufficientbalance) {
		super(errorMessage);
		this.insufficientbalance= insufficientbalance;
	}
	@Override
	public String getMessage() {
		String errMsg=super.getMessage() ;
		String finalMsg=errMsg + " => " +insufficientbalance;
		return finalMsg;
	}

}
