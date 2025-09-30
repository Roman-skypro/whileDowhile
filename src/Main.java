//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Циклы: while и do-while");

        // task 1
        System.out.println("Задача 1");

        int firstFriday = 5;
        for (; firstFriday <= 31; firstFriday = firstFriday + 7) {
            System.out.println("Сегодня пятница " + firstFriday + " число. Необходимо подготовить отчет");
        }

        // task 2
        System.out.println("Задача 2");

        //  вариант решенияс do-while
        int totalDistance = 42195;
        int distance = 500;
        int currentDistance = 0; // оставшееся растояние
        do {
            int distanceTraveled = totalDistance - currentDistance;
            if (distanceTraveled > 0) {
                System.out.println("Держитесь! Осталось" + distanceTraveled + " метров. ");
            } else {
                break;
            }
            currentDistance = currentDistance + distance;
        } while (currentDistance <= totalDistance);

        // решение с for
        System.out.println("Решение с for");
        for (int currentDistance1 = 0; currentDistance1 <= totalDistance; currentDistance1 = currentDistance1 + distance)
        {
            int remaining = totalDistance - currentDistance1;
            if (remaining > 0) {
                System.out.println("Держитесь! Осталось " + remaining + " метров.");
            }
        }

            // task 3
        System.out.println("Задача 3");

        int totalBudget = 1000;
        int currentDay = 1;
        int remainingMoney = totalBudget;
        while (remainingMoney >= 100) {
            if (currentDay % 5 == 0) {
                currentDay++;
                continue;
            }
            remainingMoney -= 100;
            currentDay++; }
            int days = currentDay - 1;
            System.out.println("На " + days + " дней хватит бюджета (через while).");


        for (; remainingMoney >= 100; currentDay++) {
            if (currentDay % 5 == 0) {
                continue;}
            remainingMoney -= 100;
            days = currentDay;
        }
        System.out.println("На " + days + " дней хватит бюджета (через for).");

        //Task 4
        System.out.println("Задача 4");

        int month = 0;
        int total = 0;
        int monthlyAddition = 15_000;
        double interestRate = 0.07;
        int goal = 12_000_000;
        while (true) {
            month = month + 1;
            total = total + monthlyAddition;
            if (month % 6 == 0) {
                total += total * interestRate;
            }
            System.out.println("Месяц " + month + ": накоплено " + total);
            if (total >= goal) {
                break;
            }
        }

            // task 5
        System.out.println("Задача 5");

        int charge = 20;

        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            minute = minute + 1;
            if (minute % 10 == 0) {
            overheats = overheats = 1;
            System.out.println("Перегрев! Прерывание зарядки на 2 минуты. Перегревов: " + overheats);
            if (overheats > 3) {
            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
            break;
            } minute = minute + 2;
                continue;
            } charge = charge + 2;
            if (charge > 100) {
                charge = 100;
            }
        }
        System.out.println("Время зарядки составило " + minute + " минут");

        }
}
