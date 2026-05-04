
public final class ContractualEmp extends Emp {
	private float incentives;
	
	public ContractualEmp() {
		
	}
	
	
	
	public ContractualEmp(int empNo, String name, float basicSalary, float incentives) {
		super(empNo, name, basicSalary);
		this.incentives = incentives;
	}
	
	
	public float getIncentives() {
		return incentives;
	}
	public void setIncentives(float incentives) {
		this.incentives = incentives;
	}
	
	@Override
	public float processSalary() {
		// TODO Auto-generated method stub
		float finalSalary=getBasicSalary()+incentives;
		return finalSalary;
	}
	

}
