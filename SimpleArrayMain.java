
public class SimpleArrayMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers=new int[5];
		numbers[0]=45;
		numbers[1]=54;
		numbers[2]=78;
		numbers[3]=44;
		numbers[4]=190;
		
		int arraySize =numbers.length;
		System.out.println("Array size is : "+arraySize);
		for(int i=0;i<arraySize;i++) {
			System.out.println("numbers ["+i+"] =  "+numbers[i]);
		}
		
		System.out.println("====================================================");
		
		String[] singers= {"Arijit Singh","Shreya Ghoshal","Atif Aslam","Jubin Nautiyal","Sonu Nigam","Shankar Mahadevan"};
		for(String singer : singers)
			System.out.println(singer);
	}

}
