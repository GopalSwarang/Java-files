
public class InterfaceMain {
	
	public static void main(String[] args) {
		System.out.println("Todays exchange rate : ");
		System.out.println("USD to INR : "+CurrencyConverter.DOLLER_TO_RUPEE);
		System.out.println("Pound to Rupees : "+CurrencyConverter.POUND_TO_RUPEE);
		
		// TODO Auto-generated method stub
		CurrencyConverter converter;
		converter = new DollerToRupeeConverter();
		float inr=converter.doConvert(10000);
		System.out.println("$10000 = INR "+inr ); 
		System.out.println("==============================================");

		converter=new RupeeToPoundConverter();
		float gbp=converter.doConvert(5000000);
		System.out.println("INR 50000 = GBP: "+gbp);
	}
}
