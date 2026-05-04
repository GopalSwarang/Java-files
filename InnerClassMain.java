
public class InnerClassMain {

	public static void main(String[] args) {
		Window.Dialog dialogObj= new Window.Dialog();
		dialogObj.showvalues();
		System.out.println("==========================");
		
		Window windowObj=new Window();
		Window.Frame frameObj = windowObj.new Frame();
		frameObj.printValues();
		System.out.println("===============================");
		
		windowObj.displayMessage();
		System.out.println("==================================");
		
		// Euro to Rupee
		CurrencyConverter converter;
		converter=new CurrencyConverter() { // Anonymous inner class 
			
			@Override
			public float doConvert(float amountInEuros) {
				// TODO Auto-generated method stub
				
				return amountInEuros * 105.32f;
			}
		}; //Anonymous Inner Class Ends
		float amountInRupees=converter.doConvert(50000);
		System.out.println("Amount in Rupees = "+amountInRupees);
		System.out.println("===================================================");
	}

}
