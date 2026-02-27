public class MathDemo {

    
    

    public static int min(int a, int b) {
        return (a < b) ? a : b;
    }

    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    public static int sum(int[] args) {
        int total = 0;
        for (int num : args) {
            total += num;
        }
        return total;
    }

    public static float mean(int[] args) {
        if (args.length == 0) return 0;
        return (float) sum(args) / args.length;
    }

    public static int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }



    // Defining these methods as static allows them to be called directly on the class without needing to create an instance of MathDemo.
    // Since these utility methods don't rely on any instance variables or object state, making them static is more efficient, cleaner, and follows the same pattern as Java's built-in Math class .

    // test 
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("min(3, 7):       " + min(3, 7));
        System.out.println("max(3, 7):       " + max(3, 7));
        System.out.println("sum({1..5}):     " + sum(numbers));
        System.out.println("mean({1..5}):    " + mean(numbers));
        System.out.println("factorial(5):    " + factorial(5));
    }
}
