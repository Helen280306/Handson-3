public class ExpressionPractice {
    public static void main(String[] args) {

        System.out.println("=== EXPRESSIONS ===");

        int a = 10;
        int b = 5;

        int sum = a + b;
        int product = a * b;
        boolean isGreater = a > b;
        String text = "Hello" + "World";
        double powResult = Math.pow(2, 3);

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
        System.out.println("Is a > b: " + isGreater);
        System.out.println("Concat: " + text);
        System.out.println("Math.pow: " + powResult);

        System.out.println("\n=== STATEMENTS ===");

        int score;
        score = 85;

        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println(i);
        }

        System.out.println("\n=== BLOCKS ===");

        int x = 15;

        if (x > 10) {
            String category = "High";
            System.out.println("x: " + x);
            System.out.println("category: " + category);
        }

        for (int i = 1; i <= 3; i++) {
            int iteration = i;
            System.out.println("Iteration: " + iteration);
        }

        int outerVariable = 100;

        {
            int innerVariable = 50;
            System.out.println("outerVariable: " + outerVariable);
            System.out.println("innerVariable: " + innerVariable);
            outerVariable += 25;
        }

        System.out.println("outerVariable after block: " + outerVariable);
        // System.out.println(innerVariable);  // akan error karena tidak dalam scope
    }
}

