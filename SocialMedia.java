
public class SocialMedia {
	private String name;
	private int usage; //Percentage
	
	
	public void assignvalues(String nm, int us) {
		name=nm;
		usage=us;
	}
	public String getValues() {
		String mediaInfo="Name: "+name+ "\nUsage % : "+usage;
		return mediaInfo;
	}
}
