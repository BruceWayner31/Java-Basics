package Lesson3;

import java.util.Scanner;

public class Cinema {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String type = scan.nextLine();
        int rows = Integer.parseInt(scan.nextLine());
        int columns = Integer.parseInt(scan.nextLine());
        double total = 0;
        if ("Premiere".equals(type)) {
            total = (rows * columns) * 12;
        } else if ("Normal".equals(type)) {
            total = (rows * columns) * 7.50;

        } else if ("Discount".equals(type))
        {
            total=(rows*columns)*5;

        }
        System.out.printf("%.2f leva",total);

    }
}
