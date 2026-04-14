package Lesson3;

import java.util.Scanner;

public class ExamTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Четене на входа
        int examHour = Integer.parseInt(scanner.nextLine());
        int examMinute = Integer.parseInt(scanner.nextLine());
        int arrivalHour = Integer.parseInt(scanner.nextLine());
        int arrivalMinute = Integer.parseInt(scanner.nextLine());

        // 2. Превръщаме всичко в общ брой минути от началото на денонощието
        int examTimeInMinutes = (examHour * 60) + examMinute;
        int arrivalTimeInMinutes = (arrivalHour * 60) + arrivalMinute;

        // 3. Намираме разликата
        // Ако е положителна -> закъснял е. Ако е отрицателна -> подранил е.
        int diff = arrivalTimeInMinutes - examTimeInMinutes;

        // 4. Отпечатваме първия ред (статуса)
        if (diff > 0) {
            System.out.println("Late");
        } else if (diff >= -30) {
            // Ако е между 0 и -30 включително
            System.out.println("On time");
        } else {
            // Ако е по-малко от -30 (т.е. -31, -45, -100...)
            System.out.println("Early");
        }

        // 5. Отпечатваме втория ред (детайлите), само ако има разлика
        if (diff != 0) {
            // Взимаме абсолютната стойност (махаме минуса, за да смятаме лесно часове/минути)
            int absDiff = Math.abs(diff);
            int hours = absDiff / 60;
            int minutes = absDiff % 60;

            if (diff > 0) {
                // Логика за закъснение (след изпита)
                if (hours > 0) {
                    System.out.printf("%d:%02d hours after the start%n", hours, minutes);
                } else {
                    System.out.printf("%d minutes after the start%n", minutes);
                }
            } else {
                // Логика за подраняване (преди изпита)
                if (hours > 0) {
                    System.out.printf("%d:%02d hours before the start%n", hours, minutes);
                } else {
                    System.out.printf("%d minutes before the start%n", minutes);
                }
            }
        }
    }
}
