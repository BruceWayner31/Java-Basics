package lesson2;

import java.util.Scanner;

public class Shopping
{
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double budget=Double.parseDouble(scan.nextLine());
        double VideoCards=Double.parseDouble(scan.nextLine());
        double cpu=Double.parseDouble(scan.nextLine());
        double RAM=Double.parseDouble(scan.nextLine());
       double VideoCardsSum=VideoCards*250;
        double cpusum=(VideoCardsSum*0.35)*cpu;
        double RAMSUM=RAM*(VideoCardsSum*0.1);
        double total=VideoCardsSum+cpusum+RAMSUM;
        if(VideoCards>cpu)
        {
            double diff=total*0.15;
            total=total-diff;
        }

        if(budget>total)
        {
            double diff=budget-total;
            System.out.printf("You have %.2f leva left.",diff);
        }
        else{
            double diff=total-budget;
            System.out.printf("Not enough! You need %.2f leva more.",diff);
        }

    }
}
