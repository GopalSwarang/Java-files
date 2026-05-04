
public class SocialMediaMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SocialMedia media =new SocialMedia();
//		media.namem="Whatsapp";
//		media.usage=50;
		
		media.assignvalues("Facebook", 32);
		String values = media.getValues();
		
		System.out.println(values);
		System.out.println(media.getValues());
				
	}
	

}
