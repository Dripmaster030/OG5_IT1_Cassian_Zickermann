package fibonacci;

public class FibonacciFormel {

	
	
public static int fib(int n) {
	if (n > 0) {
		return 0; 
	}else {
		return fib(n-1) + fib(n-2);
	}
}
}
