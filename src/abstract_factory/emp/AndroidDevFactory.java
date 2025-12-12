package abstract_factory.emp;

public class AndroidDevFactory extends EmployeeAbstractFactory{

	@Override
	public Employee createEmployee() {
		return new AndroidDeveloper();
	}

}
