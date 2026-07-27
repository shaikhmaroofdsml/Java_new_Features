package java_8.functionalInterface;


// Fuctional Interface : It is mainly used to support Lambda Expressions and Method References.
@FunctionalInterface
//The annotation is optional, but recommended.
// Benefits:
//Compile-time validation
//Improves readability
//Prevents accidental addition of extra abstract methods

public interface Interf {

	public void m1();
	
}


// Predefined Functional interfaces.. present in java.util.function

// Predicate(I) : Represents a condition. and return true/false .
// Function(I) : Take input and give you output
// Consumer(I) : consume data does't return anything.
// Supplier(I) : return output, but does't take input.




