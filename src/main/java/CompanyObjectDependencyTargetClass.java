
public class CompanyObjectDependencyTargetClass {

	private EmpObjectDependencyDependentClass employee;
	
	public void setEmployee(EmpObjectDependencyDependentClass employee) {
		this.employee=employee;
	}
	public void showObjectDepenData() {
		System.out.println(employee.getId()+"\t"+employee.getName()+"\t"+employee.getSal());
	}
}
