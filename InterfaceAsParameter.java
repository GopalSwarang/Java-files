
public class InterfaceAsParameter {
	private static float performCurrencyConversion(CurrencyConverter converter, float amount) {
		float convertedAmount=converter.doConvert(amount);
		return convertedAmount;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		float resultantAmount=performCurrencyConversion(new DollerToRupeeConverter(), 1000);
		System.out.println(resultantAmount);
		System.out.println("================================");
		
		resultantAmount=performCurrencyConversion(new RupeeToPoundConverter(), 10000);
		System.out.println(resultantAmount);
		System.out.println("=============================");
		
	}

}
