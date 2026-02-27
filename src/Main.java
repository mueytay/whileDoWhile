//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задание 1
        int firstFriday = 3;
        for (; firstFriday <= 31; firstFriday = firstFriday + 7) {

            System.out.println("Сегодня пятница " + firstFriday + "е число. Необходимо подготовить отчет");
        }
        // Задание 2.1
        System.out.println("Задание 2");
        int passingDistance = 0;
        int remainingDistance;
        do {
            passingDistance = passingDistance + 500;
            remainingDistance = 42195 - passingDistance;
            if (remainingDistance > 0)
                System.out.println("Держитесь! Осталось " + remainingDistance + "  метров");
        } while (passingDistance <= 42195);
        // Задание 2.2
        System.out.println("Задание 2.2");
        int passedDistanse = 0;
        int remain;
        for (; passedDistanse <= 42195; passedDistanse = passedDistanse + 500) {
            remain = 42195 - passedDistanse;
            System.out.println("Держитесь! Осталось " + remain + "  метров");
        }
        // задание 3.1

        System.out.println("Задание 3.1");
        int budget = 1000;
        int parkingDay = 1;
        //Проверка если бюджет только 100
        if (budget == 100) {
            System.out.println("Вам хватит на 1 день парковки");
        }
        while (budget >= 100) {
            parkingDay++;
            if (parkingDay % 5 == 0) {
                continue;
            }
            budget = budget - 100;
            if (budget == 100) {
                System.out.println("Вам хватит на " + parkingDay + " дней парковки");
            }

        }
        // задание 3.2

        System.out.println("Задание 3.2");

        int budget1 = 1500;
        int totalPakingDays = 1;
        for (; budget1 >= 100; totalPakingDays++) {

            if (totalPakingDays % 5 == 0) {
                continue;
            }
            budget1 = budget1 - 100;
            if (budget1 == 0) {
                System.out.println("Вам хватит на " + totalPakingDays + " дней парковки");
            }
        }
        // задание 4

        System.out.println("Задание 4");
        int month = 0;
        int total = 0;
        while (true) {
            month = month + 1;
            total = total + 15000;
            if (month % 6 == 0) {

                total = total + (total * 7) / 100;


            }
            if (total >= 12_000_000) {
                System.out.println("Пользователю понадобиться " + month + " месяцев для накопления " + total);
                break;
            }

        }
        // задание 5

        System.out.println("Задание 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge <= 100) {
            minute++;
            charge = charge + 2;
            if (minute % 10 == 0) {
                minute = minute + 2;
                overheats++;
                System.out.println("случился перегрев");

                continue;
            }

            if (overheats >= 3) {
                System.out.println("Время зарядки составило " + minute + charge);
                break;
            }
        }
    }
}

