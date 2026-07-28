package methodReference;

public class Employee {

	int eno;
	String name;
	
	
	public Employee(int eno, String name) {
		super();
		this.eno = eno;
		this.name = name;
	}


	@Override
	public String toString() {
		return "Employee [eno=" + eno + ", name=" + name + "]";
	}
	
	
}
