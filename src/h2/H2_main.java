package h2;

public class H2_main {
	private static final int CACHE_SIZE = 1000;
	private static int[] fibCache = new int[CACHE_SIZE];

	public static void main(String[] args) {
		
			
		}

		public static void benchmark(int n) {

			long start, end;
			int result;

			
			start = System.nanoTime();
			result = fibonacci(n);
			end = System.nanoTime();
			System.out.println("Result (fibonacci): " + result);
			System.out.println("Elapsed nanoseconds (fibonacci): " + (end - start));

			
			fibCache = new int[CACHE_SIZE];

			
			start = System.nanoTime();
			result = fibonacciCached(n);
			end = System.nanoTime();
			System.out.println("Result (fibonacciCached): " + result);
			System.out.println("Elapsed nanoseconds (fibonacciCached): " + (end - start));

			
			start = System.nanoTime();
			result = fibonacciIterative(n);
			end = System.nanoTime();
			System.out.println("Result (fibonacciIterative): " + result);
			System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (end - start));
		}

		
		public static int fibonacci(int n) {
			if (n == 1 || n == 2) {
				return 1;
			}
			return fibonacci(n - 1) + fibonacci(n - 2);
		}

		
		public static int fibonacciCached(int n) {
			if (n == 1 || n == 2) {
				return 1;
			}

			if (n < CACHE_SIZE && fibCache[n] != 0) {
				return fibCache[n];
			}

			int value = fibonacciCached(n - 1) + fibonacciCached(n - 2);

			if (n < CACHE_SIZE) {
				fibCache[n] = value;
			}

			return value;
		}

		
		public static int fibonacciIterative(int n) {
			if (n == 1 || n == 2) {
				return 1;
			}

			int prev2 = 1; 
			int prev1 = 1; 
			int current = 0;

			for (int i = 3; i <= n; i++) {
				current = prev1 + prev2;
				prev2 = prev1;
				prev1 = current;
			}

			return current;

	}

}
