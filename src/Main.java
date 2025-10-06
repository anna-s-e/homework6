public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        int firstFriday = 5;
        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + day + " -е число. Необходимо подготовить отчет");
            }
        }
        System.out.println("Задание 2. Вариант 1");
        int distanceTraveled = 0;
        int marathonDistance = 42195;
        int remainingDistance = marathonDistance - distanceTraveled;
        do {
            if (distanceTraveled % 500 == 0) {
                System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
            }
            distanceTraveled++;
            remainingDistance = marathonDistance - distanceTraveled;
        } while (distanceTraveled <= marathonDistance);
        System.out.println("Задание 2. Вариант 2");
        for (distanceTraveled = 0; distanceTraveled <= marathonDistance; distanceTraveled++) {
            if (distanceTraveled > 0 && distanceTraveled % 500 == 0) {
                remainingDistance = marathonDistance - distanceTraveled;
                System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
            }
        }
        System.out.println("Задание 3. Вариант 1");
        int theAmount = 500;
        int numberOfDays = 0;
        while (theAmount >= 100) {
            numberOfDays = numberOfDays + 1;
            if (numberOfDays % 5 == 0)
                continue;
            theAmount = theAmount - 100;
        }
        System.out.println("Вы можете оставить машину на " + numberOfDays + " дней");
        System.out.println("Задание 3. Вариант 2");
        for (; theAmount >= 100; ) {
            theAmount = theAmount - 100;
            if (numberOfDays % 5 == 0)
                continue;
            numberOfDays = numberOfDays + 1;
        }
        System.out.println("Вы можете оставить машину на " + numberOfDays + " дней");
        System.out.println("Задание 4");
        int month = 0;
        double total = 0;
        int monthlyInvestment = 15000;
        while (total < 12_000_000) {
            total = total + monthlyInvestment;
            month++;
            if (month % 6 == 0) {
                total = total * 1.07;
            }
            System.out.println("Всего за " + month + " месяц мы имеем " + total + " рублей");
            if (total >= 12_000_000) {
                System.out.println("Мы накопили необходимую сумму");
                break;
            }
        }
        System.out.println("Задание 5");
        int charge = 20; //текущий уровень заряда
        int minute = 0; //счетчик времени зарядки
        int overheats = 0; //количество перегревов
        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                minute = minute + 2;
                System.out.println("Перегрев");
                if (overheats >= 3) {
                    break;
                }
                continue;
            }
            charge = charge + 2;
        }
        System.out.println(charge + " %. Досрочное завершение зарядки. Время зарядки составило " + minute + " минут");
    }
}









