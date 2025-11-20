public class BooleanOperationsPractice {
    public static void main(String[] args) {

        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        boolean isLoggedIn = true;
        boolean hasPermission = false;

        System.out.println(isLoggedIn && hasPermission);
        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);

        boolean isWeekend = false;
        boolean isHoliday = true;

        System.out.println(isWeekend || isHoliday);
        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);

        boolean isRaining = true;
        boolean isSunny = !isRaining;

        System.out.println(isSunny);
        System.out.println(!(!isRaining));
        System.out.println(!(5 > 3));

        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        boolean outstanding = attendanceGood && gradesHigh && behaviorGood;
        boolean satisfactory = attendanceGood && (gradesHigh || behaviorGood);
        boolean needsImprovement = !attendanceGood || !behaviorGood;

        System.out.println(outstanding);
        System.out.println(satisfactory);
        System.out.println(needsImprovement);

        System.out.println("\n=== APLIKASI PRAKTIS ===");

        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean deniedAccess = !(normalAccess || emergencyAccess);

        System.out.println(normalAccess);
        System.out.println(emergencyAccess);
        System.out.println(deniedAccess);

        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        boolean goodWeather = !isRaining && !isSnowing && temperature > 0;
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);

        System.out.println(goodWeather);
        System.out.println(needUmbrella);
        System.out.println(dangerousRoad);

        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        int a = 5, b = 0;

        boolean test1 = (b != 0) && (a / b > 2);
        boolean test2 = (b == 0) || (a / b > 2);

        System.out.println(test1);
        System.out.println(test2);

        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        boolean scAnd = expensiveCheck1 && expensiveCheck2;
        boolean scOr = expensiveCheck2 || expensiveCheck1;

        System.out.println(scAnd);
        System.out.println(scOr);
    }
}

