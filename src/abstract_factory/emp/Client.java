package abstract_factory.emp;

public class Client {

	public static void main(String[] args) {
		
		Employee emp = EmployeeFactory.getEmployee(new AndroidDevFactory());
		emp.name();
		
		Employee emp1 = EmployeeFactory.getEmployee(new WebDevFactory());
		emp1.name();
	}
	
}
