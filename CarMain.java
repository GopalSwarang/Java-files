
public class CarMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car simpleCar, premiumCar;
		simpleCar = new Car();//this car does not have MusicSystem   
		
		System.out.println(simpleCar.getMake());
		System.out.println(simpleCar.getModel());
		
		Engine simpleEngine = simpleCar.getEngine();
		
		String simplePower=simpleCar.getEngine().getPower();
//		System.out.println(simplePower);
//		
//		String simpleType=simpleEngine.getType();
		System.out.println(simplePower);
		
		
		Engine premiumEngine = new Engine("2600 CC", "Diesel");
		MusicSystem premiumMusicSystem=new MusicSystem("Sony","Dolby 3D");
		premiumCar = new Car("Toyota","Innova", premiumEngine, premiumMusicSystem);
		
		String premiumPower=premiumCar.getEngine().getPower();
		
		System.out.println(premiumPower);
		
		
		//retrieving sound effect of music system of premium car
		/*String premiumSoundEffect=
				premiumCar.getMusicSystem().getSoundeffect();
		System.out.println(premiumSoundEffect);
		*/
		
		
		MusicSystem ms=premiumCar.getMusicSystem();
		if(ms != null) {		//If music system is available 
			String premiumSoundEffect = ms.getSoundeffect();
			System.out.println(premiumSoundEffect);
		}
		else {
			System.out.println("This car does not have Music System!!!!");
		}
		
		
		
		
		
		
	}

}
