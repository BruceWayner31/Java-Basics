package Lesson3;

import java.util.Scanner;

public class NewHouse {
    static void main() {
        Scanner scan = new Scanner(System.in);
        String Flower= scan.nextLine();
        int flow=Integer.parseInt(scan.nextLine());
        int budget=Integer.parseInt(scan.nextLine());
        double total=0;
        if("Roses".equals(Flower))
        {
            total=flow*5;
            if(flow>80)
            {
                total=total-(total*0.1);

            }

            if (budget>total)
            {
                double diff=budget-total;
                System.out.printf("Hey, you have a great garden with %d %s and %.2f leva left.",flow,Flower,diff);
            }
            else
            {

                double diff=total-budget;
                System.out.printf("Not enough money, you need %.2f leva more.",diff);
            }
        }
        else if("Dahlias".equals(Flower))
        {
            total=flow*3.8;
            if(flow>90)
            {
                total=total-(total*0.15);

            }

            if (budget>total)
            {
                double diff=budget-total;
                System.out.printf("Hey, you have a great garden with %d %s and %.2f leva left.",flow,Flower,diff);
            }
            else
            {

                double diff=total-budget;
                System.out.printf("Not enough money, you need %.2f leva more.",diff);
            }
        }
        else if("Tulips".equals(Flower))
        {
            total=flow*2.8;
            if(flow>80)
            {
                total=total-(total*0.15);

            }

            if (budget>total)
            {
                double diff=budget-total;
                System.out.printf("Hey, you have a great garden with %d %s and %.2f leva left.",flow,Flower,diff);
            }
            else
            {

                double diff=total-budget;
                System.out.printf("Not enough money, you need %.2f leva more.",diff);
            }
        }
        else if("Narcissus".equals(Flower))
        {
            total=flow*3;
            if(flow<=120)
            {
                total=total+(total*0.15);

            }

            if (budget>total)
            {
                double diff=budget-total;
                System.out.printf("Hey, you have a great garden with %d %s and %.2f leva left.",flow,Flower,diff);
            }
            else
            {

                double diff=total-budget;
                System.out.printf("Not enough money, you need %.2f leva more.",diff);
            }
        }
        else if("Gladiolus".equals(Flower))
        {
            total=flow*2.5;
            if(flow<=80)
            {
                total=total+(total*0.20);

            }

            if (budget>total)
            {
                double diff=budget-total;
                System.out.printf("Hey, you have a great garden with %d %s and %.2f leva left.",flow,Flower,diff);
            }
            else
            {

                double diff=total-budget;
                System.out.printf("Not enough money, you need %.2f leva more.",diff);
            }
        }
    }
}
