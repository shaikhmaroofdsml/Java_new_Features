package java_8.defaultStaticMethod;

import java.util.function.Predicate;

public class Test implements Interf {
	
	
	// Without affecting implementation classes if we want to use add new features to the interface then we should use default method.
	// if we add m2 then we need to override it in implementation class (backward comparability issue)
	
		public static void main(String[] args) {
			
//			Test t = new Test();
//			t.m1();
			

			
			
		}

	@Override
	public void m2() {
		System.out.println("this is default method in interface");
		
	}
	
	@Override
	public void m1() {
		System.out.println("this is overrided default method ");
		
	}
	
	
}


// Can we Override a Default Method?
// Yes
//
//5. Can we call Default Method using Interface Name?
//No, but we can provide interface reference 
// Interf i = new Test();
//i.m1();