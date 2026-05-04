
public class PersonMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person pm = new Person();
		Person cm = new Person("Devendra Fadanvis", 55);
		Person persident = new Person(64, "Draupadi Murmu");
		
		
		System.out.println("Person count is  "+Person.personCount);
		System.out.println("Person_count is  "+pm.getperson_count());
		System.out.println("Person_count is  "+pm.getName());

		
		
		

	}

}
