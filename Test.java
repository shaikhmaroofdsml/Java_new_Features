package java_8;

import com.sun.org.apache.xml.internal.security.algorithms.implementations.IntegrityHmac;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Test {


	// Lamda Excpression ::
//	Its a nameless function, without return type,without Access modifier.

//	() -> System.out.println("Hello ...");
	
	// return is not required without curly braces.
	
	public static void main(String[] args) {

//		System.out.println("Testing ...");

		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(20);
		al.add(30);
		al.add(50);
		al.add(15);

		Comparator<Integer> c =  (i1,i2) -> (i1<i2)?-1 : (i1>i2)?1:0;
		Collections.sort(al,c);
		System.out.println(al);
	}

	
	
//	public void m1(int a , int b)
//	{
//		System.out.println("Hello, This is normal way .... " + (a+b));
//	}



	
//	() -> System.out.println("Hello, This is Lamda expression way .... ");
//	(a,b) -> System.out.println("Hello, This is Lamda expression way .... ");
	
	// # To call lamda expression functional interface is required.
	
//	#Functional Interface :: Only one abstract method.
//	Runnable, Callable, Comparable, ActionListener
	
	
}
