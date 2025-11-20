public class ComparisonOperationsPractice {
    public static void main(String[] args) {

        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        int firstNum = 25, secondNum = 18;

        System.out.println("firstNum > secondNum: " + (firstNum > secondNum));
        System.out.println("firstNum < secondNum: " + (firstNum < secondNum));
        System.out.println("firstNum >= secondNum: " + (firstNum >= secondNum));
        System.out.println("firstNum <= secondNum: " + (firstNum <= secondNum));
        System.out.println("firstNum == secondNum: " + (firstNum == secondNum));
        System.out.println("firstNum != secondNum: " + (firstNum != secondNum));

        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        double price1 = 19.99, price2 = 20.0;

        System.out.println("price1 < price2: " + (price1 < price2));
        System.out.println("Perbedaan < 1.0: " + ((price2 - price1) < 1.0));

        double sum = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 == 0.3 ? " + (sum == 0.3));
        System.out.println("Nilai sebenarnya 0.1 + 0.2: " + sum);

        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        char letter1 = 'A', letter2 = 'B';

        System.out.println("letter1 < letter2: " + (letter1 < letter2));
        System.out.println("'a' < 'A': " + ('a' < 'A'));
        char digit = '5';
        System.out.println("digit >= '0' dan digit <= '9': " + (digit >= '0' && digit <= '9'));

        System.out.println("\n=== PERBANDINGAN STRING ===");

        String name1 = "Java";
        String name2 = "Java";

        System.out.println("name1 == name2: " + (name1 == name2));

        String name3 = new String("Java");

        System.out.println("name1 == name3: " + (name1 == name3));
        System.out.println("name1.equals(name3): " + name1.equals(name3));
        System.out.println("Case-sensitive: " + name1.equals("java"));
        System.out.println("Case-insensitive: " + name1.equalsIgnoreCase("java"));

        System.out.println("\n=== APLIKASI PRAKTIS ===");

        int grade = 85, passingGrade = 60, honorRoll = 90;

        System.out.println("Lulus: " + (grade >= passingGrade));
        System.out.println("Honor roll: " + (grade >= honorRoll));

        int age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21;

        System.out.println("Boleh mengemudi: " + (age >= drivingAge));
        System.out.println("Boleh memilih: " + (age >= votingAge));
        System.out.println("Boleh minum alkohol: " + (age >= drinkingAge));

        int originalPrice = 100, discountThreshold = 50, customerAge = 65, seniorAge = 60;

        System.out.println("Diskon bulk: " + (originalPrice > discountThreshold));
        System.out.println("Diskon senior: " + (customerAge >= seniorAge));
        System.out.println("Kelayakan diskon akhir: " + ((originalPrice > discountThreshold) || (customerAge >= seniorAge)));

        System.out.println("\n=== PENGUJIAN BATAS ===");

        int score = 100;

        System.out.println("Score dalam rentang 0-100: " + (score >= 0 && score <= 100));

        int test1 = 0, test2 = 100, test3 = -1, test4 = 101;
        System.out.println("0 dalam rentang: " + (test1 >= 0 && test1 <= 100));
        System.out.println("100 dalam rentang: " + (test2 >= 0 && test2 <= 100));
        System.out.println("-1 dalam rentang: " + (test3 >= 0 && test3 <= 100));
        System.out.println("101 dalam rentang: " + (test4 >= 0 && test4 <= 100));

        int temp = 15;
        System.out.println("Suhu dalam rentang -10 sampai 40: " + (temp >= -10 && temp <= 40));

        int height = 175, minHeight = 160, maxHeight = 200;
        System.out.println("Tinggi dalam rentang: " + (height >= minHeight && height <= maxHeight));

        int nilai = 85;
        if (nilai >= 90) {
            System.out.println("Grade: A");
        } else if (nilai >= 80) {
            System.out.println("Grade: B");
        } else if (nilai >= 70) {
            System.out.println("Grade: C");
        } else if (nilai >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}

