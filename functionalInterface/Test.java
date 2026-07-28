package java_8.functionalInterface;

import java.util.function.BiConsumer;

public class Test {

	public static void main(String[] args) {
//		Interf i = () -> System.out.println("Hello, By lamda expression.....");
//		i.m1();
		
		
//		ArrayList<Integer> al = new ArrayList<Integer>();
//		al.add(10);
//		al.add(40);
//		al.add(50);
//		al.add(20);
//		
//		System.out.println(al);
//		
//		Comparator<Integer> c = (i1,i2) -> (i1<i2)? -1 : (i1 > i2) ? 1 : 0;
//		
//		Collections.sort(al,c);
//		
//		System.out.print(al + " ");
		
		// # Sort employee names based on alphabetical order.
		
//		ArrayList<Employee> al = new ArrayList<Employee>();
//		al.add(new Employee("durga",20));
//		al.add(new Employee("shaikh",30));
//		al.add(new Employee("dharma",40));
//		al.add(new Employee("ayush",80));
//		
//		System.out.println(al);
//		
//		Collections.sort(al,(e1,e2)-> e1.name.compareTo(e2.name));
//		System.out.println(al);
//		
//		for(Employee i:al) 
//		{
//			System.out.println(i);
//		}
		
		// Functional Interfaces :
//		Predicate(I) : used to check boolean condition.                   ###########################################################################
		
//		Predicate<Integer> p =  i-> i%2 ==0;
//		System.out.print(p.test(10));
		
//		Check wheather length of the string is greater than 5 or not.		
		
//		
//		String[] s = {"nagesh","sameer","hameed","arun", "babu"}; 
//		
//		Predicate<String> p =  s1 -> s1.length() >5;
//		for(String s1 : s) 
//		{
//			if(p.test(s1)) 
//			{
//				System.out.println(s1);
//			}
//			
//		}
		
		
//		Check wheather the salary of employee is less than 25000; or not.
		
//		ArrayList<Employee> al = new ArrayList<Employee>();
//		al.add(new Employee("ahad",25,583333));
//		al.add(new Employee("shaikh",26,330000));
//		al.add(new Employee("ravi",27,20000));
//		al.add(new Employee("harun",29,330000));
//		
//		Predicate<Employee> p = e -> e.salary < 25000;
//		for(Employee e1: al) 
//		{
//			if(p.test(e1)) 
//			{
//				System.out.println(e1);
//			}
//		}
		
		// # Predicate Joining .
		
//		Predicate<T> provides three important methods for joining/combining conditions:
//
//			and() :: Both the condition should satisfy
//			or()  :: one condition should satisfy
//			negate() ::  Reverse the result of predicate.
		
		// Check whether the number are even and greater than 10.
		
//		int [] x = {10,50,5,4,7,9,33,12,15};
//		
//		Predicate <Integer> p1 = i-> i%2 == 0;
//		Predicate <Integer> p2 = i-> i > 10;
//		
//		for(int x1:x) 
//		{
//			if(p1.and(p2).test(x1)) 
//			{
////				System.out.print(x1 + " "); // 50 12 
//			}
//		}
//		
//		
//		// or()  :: one condition should satisfy
//		
//		for(int x1:x) 
//		{
//			if(p1.or(p2).test(x1)) 
//			{
////				System.out.print(x1 + " "); // 10 50 4 33 12 15 
//			}
//		}
//		
//		
////		negate() ::  Reverse the result of predicate.
//		
//		for(int x1:x) 
//		{
//			if(p1.negate().test(x1)) 
//			{
//				System.out.print(x1 + " "); // 5 7 9 33 15  // in p1 we are asking for even numbers 
//											// but here we are getting odd numbers that is negate()
//			}
//		}
		
		
		
//		BI-PREDICATE :: Take two arguments as input and return boolean value. ###########################################################################

		//		Examples :: 
		

//		Compare username and password
//		Check employee name and salary
//		Validate age and marks

		
//		Compare two numbers
		
//		BiPredicate<Integer, Integer> bp = (a,b) -> a>b;
//		System.out.println(bp.test(20, 10));
//		System.out.println(bp.test(15, 30));
		
		
//		##Check Equality
//		Compare two strings
		
//		BiPredicate<String, String> eq = (a,b)-> a.equals(b);
//		System.out.print(eq.test("shaikh", "SHAIKH")); // 
		
//		Check Sum 
		
//		BiPredicate<Integer, Integer> sum = (a,b) -> a+b == 100;
//		System.out.println(sum.test(10, 9));
//		
//		BiPredicate<Integer, Integer> sum1 = (a,b) -> a+b >= 100;
//		System.out.println(sum1.test(10, 90));
//		
//		BiPredicate<Integer, Integer> sum2 = (a,b) -> a+b <= 100;
//		
//		System.out.println(sum2.test(10, 100));
		
		
		// #CHeck the students are eligible or not. #
//		
//		BiPredicate<Integer, Integer> eligible = 
//				(marks, age) -> marks >=60 && age >=18;
//			
//		System.out.println(eligible.test(75, 20));  //true means ele
//		System.out.println(eligible.test(99, 17));
//		System.out.println(eligible.test(59, 19));
//		System.out.println(eligible.test(75, 22));
		
		
//		Login validation :: check username , password
		
//		BiPredicate<String, String> login = 
//				(username, password) -> username.equals("admin")&& password.equals("admin@123");
//		System.out.println(login.test("admin", "admin@123"));
			
		
//		BiPredicate Chaining::
		
//		and() ::
		
//		BiPredicate<Integer, Integer> p1 =
//		        (a, b) -> a > b;
//
//		BiPredicate<Integer, Integer> p2 =
//		        (a, b) -> a % 2 == 0 && b % 2 == 0;
//
//		System.out.println(p1.and(p2).test(20, 10));
		
		
//		Or() ::
		
//		BiPredicate<Integer, Integer> p1 = (a, b) -> a > b;
//
//		BiPredicate<Integer, Integer> p2 =(a, b) -> a == b;
//		        
//		System.out.println( p1.or(p2).test(10, 10));
		
		
		
//		Negate() ::
//		BiPredicate<Integer, Integer> p = (a, b) -> a > b;
//
//		System.out.println( p.negate().test(20, 10));
		
		
		
		
		
		
		
		// Function : take input and return output. *********                  ###########################################################################
		
		// take input and return square of that value.
		
//		Function<Integer,Integer> f1= i->i*i;
//		System.out.println(f1.apply(2)); // 4
		
		// take input and return cube of that value.
//		Function<Integer,Integer> f2= i->i*i*i;
//		System.out.println(f2.apply(2)); // 8
		
		// Function Chaining.
//		System.out.println(f1.andThen(f2).apply(5)); // 5*5 =25 ==> 25*25*25 =15625
//		System.out.println(f1.compose(f2).apply(5)); // 5*5*5 = 125 ===> 125*125 = 15625
		//.compose(5) first f2 is execute and then f1. 
		
		
		
//		Take string and return its length.
		 
//		Function<String,Integer> f3= s->s.length();
//		System.out.println(f3.apply("shaikh"));
		
		// WAJP to return grades of the students based on marks.
		
//		Function<Student,String> f4 = s1 -> 
//		{
//			int marks = s1.marks;
//			String grades = " ";
//			if(marks >= 80) grades = "A[Distinction]";
//			else if(marks >= 60) grades = "B[First Class]";
//			else if(marks >= 50) grades = "C[Second Class]";
//			else if(marks >= 35) grades = "D[Third Class]";
//			else grades = "E[failed]";
//			return grades;
//			
//		};
//		
//		Student [] s = {
//			new Student("Durga",100),
//			new Student("sahikh",95),
//			new Student("sameer",90),
//			new Student("Sakshi",28),
//		};
//		
//		
//		for(Student s1:s) 
//		{
//			System.out.println("Student name is ::"+ s1.name);
//			System.out.println("Student marks is ::"+ s1.marks);
//			System.out.println("student grade :: " + f4.apply(s1) );
//			
//		}
		
		
//		BiFunction :: take two arguments and return result.
		
		
//		Add two numbers.
		
//		BiFunction<Integer,Integer,Integer> add=(a,b)-> a+b;
//		System.out.println(add.apply(10, 20));
		
//		Concatenate String ::
		
//		BiFunction<String, String, String> fullname = 
//				(first,last)->first + " " + last;
//				
//		System.out.print(fullname.apply("shaikh", "Maroof" ));
		
		
//		Calculate Area ::
		
//		BiFunction<Integer, Integer, Integer> area = 
//		(L,W)->L * W;	
//		System.out.print(area.apply(20, 10));
		
		
//		ArrayList<Employee> al = new ArrayList<Employee>();
//		BiFunction<Integer, String, Employee> f =
//		        (eno, name) -> new Employee(eno, name);
//				al.add(f.apply(100, "shaikh"));
//				al.add(f.apply(95, "ravi"));
//				
//		for(Employee e: al) 
//		{
//			System.out.println("Employee Number ::" + e.eno);
//			System.out.println("Employee Name ::" + e.name);
//			
//		}
//		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
//		Consumer :: Take input does't return any output.                   ###########################################################################
		
//		Consumer<String> c = s -> System.out.print(s.charAt(5));
//		c.accept("Nagesh");
		
//		Consumer<String> c1 = s -> System.out.print(s.toUpperCase());
//		c1.accept("Nagesh"+ " ");
//		
//		Consumer<String> c2 = s -> System.out.print(s.length());
//		c2.accept("Nagesh" + " ");
//		
//		// COnsumer Chaining
//		c1.andThen(c2).accept(" " + "java"+" ");
		
//		BiFunction :: It accepts two input arguments and does not return any result.
		
		// Example :: Print two values.
		
//		BiConsumer<Integer, String> bc = (id,name)-> 
//					System.out.println(id +" "+ name);
//					
//		bc.accept(101, "Shaikh");
		
		
		// Calculate and print sum.
		
//		BiConsumer<Integer, Integer> bc1 = (a,b)->
//					System.out.println("sum = "+ (a+b));// printing the sum not returning.
//					
//					bc1.accept(10, 20);
					
		// .andThen() ::
		
//		BiConsumer<String, String> bc1 = (f,l)->
//		System.out.println(f + " " + l);// printing the sum not returning.
//		
//		BiConsumer<String, String> bc2 = (f,l)->
//		System.out.println("Length = "+(f.length() + l.length()));
//		
//		bc1.andThen(bc2).accept("shaikh", "m");
					
	
		// Real Time Example with Employee class .
		Employee emp = new Employee(100,"shaikh");
		
		BiConsumer<Employee, Double> incrementSalary = (e,bonus)-> {
						System.out.println("Employee : "+ e.name);
						System.out.println("Employee : "+ bonus);
		};
		incrementSalary.accept(emp, 500000.00);
		
		
		
		
		
		
		
		
//		SUPPLIER :: A Supplier<T> does not take any input but returns a value.    ###########################################################################
		
//		Generate OTP, Generate Invoice Number, Generate Random Number ,Return Current Date
//		Return Current Time, Read Configuration, Create New Object
//		Supplier <String> s = ()-> "Hello java";
//		System.out.println(s.get());
		
		//Generate a Random Number 
		
//		Supplier <Integer> random = ()-> 
//					(int)(Math.random()*100);
//					
//		System.out.println(random.get());
		
		// Generate an OTP
		
//		Supplier <Integer> otp = ()-> 
//					(int)(Math.random()*9000) + 1000;
//		
//		System.out.println(otp.get());
		
		
		// Current Date :
		
//		Supplier <LocalDate> curr_Date = ()-> 
//					LocalDate.now();
//		Supplier <LocalTime> curr_Time = ()-> 
//					LocalTime.now();
//		
//		System.out.println(curr_Time.get());
		
		
		
//		 There will be no BiSupplier because  Supplier<T> does not take any input but returns a value.
	}
}





//  can we create object of interface ? 
//Interf i = () -> System.out.println("Hello, By lamda expression.....");
//i.m1();
// No, we cannot instantiate an interface directly. 
//However, we can create an interface reference that refers to an object of an implementing class, 
//an anonymous inner-class instance, or—in the case of a functional interface—an implementation represented by a lambda expression.