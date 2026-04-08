package lesson2;

import java.util.Scanner;

public class Shop {
    static void main() {


        Scanner scan = new Scanner(System.in);
        double HolidayPrice = Double.parseDouble(scan.nextLine());
        double Puzzles = Double.parseDouble(scan.nextLine());
        double Dolls = Double.parseDouble(scan.nextLine());
        double Bears = Double.parseDouble(scan.nextLine());
        double Minion = Double.parseDouble(scan.nextLine());
        double Trucks = Double.parseDouble(scan.nextLine());
        double count=Puzzles+Dolls+Bears+Minion+Trucks;

        Puzzles*=2.60;
        Dolls*=3;
        Bears*=4.1;
        Minion*=8.20;
        Trucks*=2;
        double total=Puzzles+Dolls+Bears+Minion+Trucks;

        if(count>=50)
        {
            double diff=total*0.25;
            total=total-diff;
        }
        double charity=total*0.10;
        total=total-charity;

        if(total>HolidayPrice)
        {
            double diff=total-HolidayPrice;
            System.out.printf("Yes! %.2f lv left.",diff);
        }
        else {
            double diff=HolidayPrice-total;
            System.out.printf("Not enough money! %.2f lv needed",diff);
        }


    }
}
