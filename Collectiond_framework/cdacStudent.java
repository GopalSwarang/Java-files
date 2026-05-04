package Collectiond_framework;

import java.util.Objects;

public class cdacStudent implements Comparable<cdacStudent> {
	private int prnNo;
	private String name;
	
	public int getPrnNo() {
		return prnNo;
	}


	public void setPrnNo(int prnNo) {
		this.prnNo = prnNo;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public cdacStudent(int prnNo, String name) {
		super();
		this.prnNo = prnNo;
		this.name = name;
	}


	@Override
	public int hashCode() {
		return Objects.hash(name, prnNo);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		cdacStudent other = (cdacStudent) obj;
		return Objects.equals(name, other.name) && prnNo == other.prnNo;
	}
	
	
	
	@Override
	public String toString() {
		return "cdacStudent [prnNo=" + prnNo + ", name=" + name + "]";
	}


	@Override
	public int compareTo(cdacStudent student2) {
		// TODO Auto-generated method stub
		
		Integer prn1 = prnNo;  
		Integer prn2 = student2.prnNo;
		int comparison = prn2.compareTo(prn1);
		
		return comparison;
	}
	

}
