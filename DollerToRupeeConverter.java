
public class DollerToRupeeConverter implements CurrencyConverter{
	@Override
	public float doConvert(float amountInDollers) {
		float amountInRupees=amountInDollers * DOLLER_TO_RUPEE;
		return amountInRupees;
	}
	
	

}
