package autoWiring;

public class Company {

	private Employee employee;
	
//	public void setEmployee(Employee employee) {
//		this.employee=employee;
//	}
	
	public Company(Employee employee) {
		this.employee=employee;
	}
	
	public void showEmpData() {
		System.out.println(employee.getId()+"\t"+employee.getName()+"\t"+employee.getSal());
	}
}
