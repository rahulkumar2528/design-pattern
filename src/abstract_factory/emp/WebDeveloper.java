package abstract_factory.emp;

public class WebDeveloper implements Employee{

	@Override
	public int salary() {
		return 45000;
	}

	@Override
	public String name() {
		System.out.println("I am Web Developer");
		return "Web Developer";
	}

}
