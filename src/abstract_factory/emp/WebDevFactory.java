package abstract_factory.emp;

public class WebDevFactory extends EmployeeAbstractFactory{

	@Override
	public Employee createEmployee() {
		return new WebDeveloper();
	}

}
