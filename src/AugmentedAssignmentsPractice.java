public class AugmentedAssignmentsPractice {
    public static void main(String[] args) {

        System.out.println("=== AUGMENTED ASSIGNMENTS DASAR ===");

        int score = 100;
        score += 25;
        System.out.println("Score += 25: " + score);
        score -= 15;
        System.out.println("Score -= 15: " + score);
        score *= 2;
        System.out.println("Score *= 2: " + score);
        score /= 4;
        System.out.println("Score /= 4: " + score);
        score %= 10;
        System.out.println("Score %= 10: " + score);

        System.out.println("\n=== PERBANDINGAN: AUGMENTED vs REGULAR ===");

        int value1 = 50, value2 = 50;
        value1 = value1 + 30;
        value2 += 30;
        System.out.println("value1: " + value1 + ", value2: " + value2);

        value1 = 80;
        value2 = 80;
        value1 = value1 * 3;
        value2 *= 3;
        System.out.println("value1: " + value1 + ", value2: " + value2);

        System.out.println("\n=== APLIKASI PRAKTIS ===");

        double bankBalance = 1000;
        bankBalance += 250;
        bankBalance -= 75;
        bankBalance *= 1.05;
        System.out.println("Saldo Akhir: " + bankBalance);

        int totalSales = 0;
        totalSales += 150;
        totalSales += 200;
        totalSales += 175;

        double productionCount = 1000;
        productionCount -= 25;
        productionCount *= 1.1;

        System.out.println("Total Sales: " + totalSales);
        System.out.println("Production Count: " + productionCount);

        System.out.println("\n=== TIPE DATA BERBEDA ===");

        double temperature = 20.5;
        temperature += 5.7;
        temperature *= 1.8;
        temperature += 32;

        System.out.println("Temperature (Fahrenheit): " + temperature);

        String message = "Hello";
        message += " World";
        message += "!";
        System.out.println("Message: " + message);

        System.out.println("\n=== INVESTASI MAJEMUK ===");

        double investment = 5000;
        investment *= 1.07;
        investment *= 1.07;
        investment *= 1.07;

        System.out.println("Nilai akhir investasi: " + investment);
        System.out.println("Profit: " + (investment - 5000));
    }
}

