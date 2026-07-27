package java_8.functionalInterface;

public class Employee {

	String name;
	int eno;
	int salary ;
	
	
	public Employee(String name, int eno, int salary) {
		super();
		this.name = name;
		this.eno = eno;
		this.salary = salary;
	}

	Employee(int eno, String name) {
        this.eno = eno;
        this.name = name;
    }


	@Override
	public String toString() {
		return "Employee [name=" + name + ", eno=" + eno + ", salary=" + salary + "]";
	}
	
	
	
	
	
}
