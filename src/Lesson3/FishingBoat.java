package Lesson3;

import java.util.Scanner;

public class FishingBoat {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int budget=Integer.parseInt(scan.nextLine());
        String season= scan.nextLine();
        int fishermans=Integer.parseInt(scan.nextLine());
        double total=0;
        switch (season) {
            case "Spring":
                total=3000;
                if(fishermans%2==0)
                {
                    total=total-(total*0.05);
                }
                break;
            case "Summer":
                total=4200;
                if(fishermans%2==0)
                {
                    total=total-(total*0.05);
                }
                break;
            case "Autumn":
                total=4200;

                break;
            case "Winter":
                total=2600;
                if(fishermans%2==0)
                {
                    total=total-(total*0.05);
                }
                break;

        }
        if(fishermans<=6)
        {
            total=total-(total*0.1);
        }
        else if(fishermans<=11)
        {
            total=total-(total*0.15);
        }
        else {
            total=total-(total*0.25);
        }
        if(budget>total)
        {
            double diff=budget-total;
            System.out.printf("Yes! You have %.2f leva left.",diff);
        }
        else{
            double diff=total-budget;
            System.out.printf("Not enough money! You need %.2f leva.",diff);
        }
    }
}
