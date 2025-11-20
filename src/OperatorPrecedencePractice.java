public class OperatorPrecedencePractice {
    public static void main(String[] args) {

        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        int a = 10, b = 5, c = 2;

        int res1 = a + b * c;
        System.out.println("a + b * c = " + res1 + "  (b*c dievaluasi terlebih dahulu: 5*2 = 10, lalu 10+10 = 20)");

        int res2 = (a + b) * c;
        System.out.println("(a + b) * c = " + res2 + "  (tanda kurung memaksa penjumlahan dulu: (10+5)*2 = 30)");

        int res3 = a * b + c / 2;
        System.out.println("a * b + c / 2 = " + res3 + "  (a*b = 50, c/2 = 1, hasil = 51)");

        int res4 = a / b + c * 2;
        System.out.println("a / b + c * 2 = " + res4 + "  (a/b = 2, c*2 = 4, hasil = 6)");

        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        int x = 15, y = 10, z = 20;

        boolean eval1 = x + y > z - 5;
        System.out.println("x + y > z - 5 -> " + eval1 + "  (x+y=25, z-5=15, 25>15 => true)");

        boolean eval2 = x > y + z / 4;
        System.out.println("x > y + z / 4 -> " + eval2 + "  (z/4=5, y+5=15, x=15, 15>15 => false)");

        boolean eval3 = (x + y) > (z - 5) && x < z;
        System.out.println("(x + y) > (z - 5) && x < z -> " + eval3 + "  ((25>15) && (15<20) => true && true => true)");

        boolean eval4 = x * 2 + y > z && y < x + 5;
        System.out.println("x * 2 + y > z && y < x + 5 -> " + eval4 + "  (x*2+y=40, 40>20 true; y<x+5 => 10<20 true => true)");

        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        boolean p = true, q = false, r = true;

        boolean logic1 = p && q || r;
        System.out.println("p && q || r -> " + logic1 + "  (&& dievaluasi sebelum ||: (true && false)=false; false || true = true)");

        boolean logic2 = p || q && r;
        System.out.println("p || q && r -> " + logic2 + "  (q&&r=false, p||false = true)");

        boolean logic3 = !p && q || r;
        System.out.println("!p && q || r -> " + logic3 + "  (!p=false, false&&q=false, false||true = true)");

        boolean logic4 = p && (q || r);
        System.out.println("p && (q || r) -> " + logic4 + "  (q||r = true, true && true = true)");

        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        int num1 = 25, num2 = 15, num3 = 30;

        boolean mix1 = num1 > num2 + 5 && num3 / 2 < num1;
        System.out.println("num1 > num2 + 5 && num3 / 2 < num1 -> " + mix1 +
                "  (num2+5=20, 25>20 true; num3/2=15, 15<25 true => true)");

        boolean mix2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10 -> " + mix2 +
                "  (aritmatika dulu: num1+num2=40 >30 true => seluruh OR short-circuit true)");

        boolean mix3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10 -> " + mix3 +
                "  ((40>30 true || 5<10 true) => true) && (15>10 true) => true");

        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        int value = 8;

        int u1 = ++value * 2;
        System.out.println("++value * 2 = " + u1 + "  (++value membuat value=9 lalu 9*2=18)");
        value = 8;

        int u2 = value++ * 2;
        System.out.println("value++ * 2 = " + u2 + "  (value++ menggunakan nilai lama 8 untuk perkalian -> 8*2=16, setelah itu value menjadi 9)");
        value = 8;

        int u3 = 2 * ++value;
        System.out.println("2 * ++value = " + u3 + "  (++value -> 9, 2*9=18)");
        value = 8;

        int u4 = -value + 10;
        System.out.println("-value + 10 = " + u4 + "  (unary minus diterapkan dulu: -8 + 10 = 2)");

        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        int aa = 5, bb = 10;
        aa += bb * 2;
        System.out.println("Setelah aa += bb * 2 -> aa = " + aa + "  (bb*2=20; aa = 5+20 = 25)");
        aa = 5;

        aa *= bb + 3;
        System.out.println("Setelah aa *= bb + 3 -> aa = " + aa + "  (bb+3=13; aa = 5*13 = 65)");
        aa = 5;

        aa = (bb > 5) ? bb * 2 : bb / 2;
        System.out.println("aa = (bb > 5) ? bb * 2 : bb / 2 -> aa = " + aa + "  (bb=10 >5 => aa=20)");

        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        a = 8; b = 4; c = 2; int d = 6;

        int expr1 = a + b * c - d;
        System.out.println("a + b * c - d = " + expr1 + "  (b*c=8; 8+8=16; 16-6=10)");

        int expr2 = (a + b) * (c - d);
        System.out.println("(a + b) * (c - d) = " + expr2 + "  ((8+4)=12, (2-6)=-4, 12 * -4 = -48)");

        boolean logicA = a > b && c < d || a == b;
        System.out.println("a > b && c < d || a == b -> " + logicA +
                "  ((a>b=true && c<d=true) => true; true || false = true)");

        boolean logicB = a > b && (c < d || a == b);
        System.out.println("a > b && (c < d || a == b) -> " + logicB +
                "  (c<d || a==b => true || false = true; a>b true && true => true)");

        double nested = ((a + b) * c) / (double) (d - 2);
        double rightSide = (a - b);
        boolean nestedComp = nested > rightSide;
        System.out.println("((a + b) * c) / (d - 2) = " + nested + "  and (a - b) = " + rightSide +
                "  -> comparison: " + nestedComp);
    }
}
