package java_8.defaultStaticMethod;

public class Main implements A,B{

	public static void main(String[] args) {
		
	}

	@Override
	public void show() {
		
		A.super.show();
		B.super.show();
		System.out.println("Test");
	}
}


// Class method > Interface default method