public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account myAccount=new Account();
		
		
		myAccount.setName("Gopal");
		myAccount.setAccountNo(1234);
		myAccount.setBalance(100.23);
		myAccount.setType("Saving");
		
		
		String info=
		myAccount.getName()+" of Account no "+myAccount.getAccountNo()+" Holds a "+myAccount.getType()+" account with balance"+
		myAccount.getBalance();
		
		System.out.println(info);
	}
	


}
