package java_8.defaultStaticMethod;

public interface Interf {

	default void m1() 
	{
		System.out.println("Default implementation .....");
	} // now implementation class not required to override it.
	
	
	static void m3() 
	{
		System.out.println("This is static method...");
	}
	void m2();
	
	// From 1.8v onward we can write main method inside interface.
	public static void main(String[] args) {
		Interf.m3();
	}
	
	
	
	
}


// 13. Are Interface Static Methods Inherited?

//No.