package Lesson3;

import java.util.Scanner;

public class Journey {
    static void main() {
        Scanner scan = new Scanner(System.in);
        double budget=Double.parseDouble(scan.nextLine());
        String season= scan.nextLine();
        String house="";
        String destination="";
        if(budget<=100)
        {
            if("summer".equals(season))
            {
                house="Camp";
                destination="Bulgaria";
                budget=budget*0.3;
            }
            else if("winter".equals(season))
            {
                house="Hotel";
                destination="Bulgaria";
                budget=budget*0.7;
            }
        }
        else if(budget<=1000)
        {
            if("summer".equals(season))
            {
                house="Camp";
                destination="Balkans";
                budget=budget*0.4;
            }
            else if("winter".equals(season))
            {
                house="Hotel";
                destination="Balkans";
                budget=budget*0.8;
            }
        }
        else{
            house="Hotel";
            destination="Europe";
            budget=budget*0.9;
        }
        System.out.printf("Somewhere in %s%n%s - %.2f",destination,house,budget);

    }
}
