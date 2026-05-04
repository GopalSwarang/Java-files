
public class Person {
	private String name;
	private int age;
	static int personCount;
	
	private static int person_count;
	
	//no. of persons ==> per mmsonCount
	
	public int getperson_count() { //Non static Method
		return person_count;		//Static Variable
	}
	       
	public Person() {
		personCount++;
		person_count++;
		// TODO Auto-generated constructor stub
		name="Narendra Modi";
		age=74;
	}

	public Person(String name, int age) {
		super();
		personCount++;
		person_count++;
		this.name = name;
		this.age = age;
	}

	public Person(int age, String name) {
		super();
		personCount++;
		person_count++;
		this.age = age;
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}
