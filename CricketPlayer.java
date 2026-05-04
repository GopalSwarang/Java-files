public class CricketPlayer {
    private String name;
    private int age;

    // Default Constructor
    public CricketPlayer() {
        System.out.println("Player() Constructor Called");
    }

    // Parameterized Constructor
    public CricketPlayer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

	public void setRuns(int i) {
		// TODO Auto-generated method stub
		
	}
}