package java_8.defaultStaticMethod;

public interface A {

	
	default void show() 
	{
		System.out.println(" A  ");
	}
}


// Multiple interface with same default method....