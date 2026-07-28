package methodReference;

import java.util.function.BiFunction;


public class Test {
	
//	Method Reference :: A Method Reference is a shorthand notation for a lambda expression that calls an existing method.
//	x -> System.out.println(x)
//	System.out::println
	
	
//	1. Static Method Reference
	public static int square(int n) 
	{
		return n*n;
	}
	
//	2. Instance Method Reference
	
	
	
	public static void main(String[] args) {

//		Function<Integer,Integer> f = x ->square(x); // Without Method Reference
//		
//		System.out.println(f.apply(5));
		 
//		Function<Integer,Integer> f1 = Test :: square; // With Method Reference to static method
//		System.out.println(f1.apply(5));
		
//		Consumer<String> c = s->System.out.println(s);//without
//		
//		Consumer<String> c1 = System.out::println; // With Method Reference
//		c.accept("Hello consumer ...");
//		c1.accept("with method reference by consumer");
		
		
//		3. Arbitrary Object Method Reference ::
		
//		List<String> names = Arrays.asList("ashish","aamar","sultan","aamer");
//		
//		names.forEach(s->System.out.println("names :: "+ s));
				
//		List<String> names = Arrays.asList("ashish","aamar","sultan","aamer");		
//		names.forEach(System.out::println);

		
		// Constructor Reference ::
		
		BiFunction<Integer,String,Employee> f = Employee::new;
		
		Employee e = f.apply(101,"shaikh");
		System.out.println(e);
		
		
		
	}
	
	
}
