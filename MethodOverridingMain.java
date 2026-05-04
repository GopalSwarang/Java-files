
public class MethodOverridingMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		OfflineTraining offlineTrg = new OfflineTraining();
		offlineTrg.conductTraining();
		
		OnlineTraining onlineTrg = new OnlineTraining("ReactJs", 40, "https://meet.google.com/134256");
		onlineTrg.conductTraining();
		System.out.println("==========================================================");
		
		System.out.println(offlineTrg.getDetails());
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println(onlineTrg.getDetails());

	}

}
