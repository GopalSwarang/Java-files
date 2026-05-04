
public class AbstractClassMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Emp[] employees=new Emp[5];
		employees[0]=new PermanantEmp(101, "James", 1000000.4f, 2300.25f, 1200.39f);
		employees[1]=new PermanantEmp(101, "Logan", 11865723.4f, 1200.25f, 2700.39f);
		employees[2]=new PermanantEmp(101, "Scott", 2030.4f, 1890.25f, 2600.39f);
		employees[3]=new ContractualEmp(101, "Robert", 5032.4f, 1460.25f);
		employees[4]=new ContractualEmp(101, "Andrew", 2000.4f, 2300.25f);
		
		
		for(Emp currentEmp : employees) {
			String empName = currentEmp.getName();
			float finalSalary= currentEmp.processSalary();
			System.out.println(empName+ " is earning a salary : "+finalSalary);
		}
		
	}

}
