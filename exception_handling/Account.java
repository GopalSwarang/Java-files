package exception_handling;

public class Account {
	private int accountNo;
	private String name;
	private float balance;

	public Account() {
		// TODO Auto-generated constructor stub
	}
	
	public Account(int accountNo, String name, float balance) {
		super();
		this.accountNo = accountNo;
		this.name = name;
		this.balance = balance;
	}
	
	public int getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(int accountNo) {
		this.accountNo = accountNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getBalance() {
		return balance;
	}

	public void setBalance(float balance) {
		this.balance = balance;
	}
	
	//deposit
	public void deposit(float amount) {
		balance += amount;
	}
	
	//withdraw
	public void withdraw(float amount) throws InsufficientBalanceException{
		//insufficient balance exception if balance is insufficient
		if(balance < amount) {
			String error ="Unable to Widraw due to insufficient balance";
			InsufficientBalanceException ix= new InsufficientBalanceException(error, balance);
		throw ix;
		}
		balance -= amount;
	}

	@Override
	public String toString() {
		return "Account [accountNo=" + accountNo + ", name=" + name + ", balance=" + balance + "]";
	}
	
	

	

}
