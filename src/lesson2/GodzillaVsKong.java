package lesson2;

import java.util.Scanner;

public class GodzillaVsKong {


    static void main() {
        Scanner scan = new Scanner(System.in);
        double budgets =Double.parseDouble(scan.nextLine());
        int stables=Integer.parseInt(scan.nextLine());
        double priceDress=Double.parseDouble(scan.nextLine());
        double decor=budgets*0.1;
        if (stables>150)
        {
            double diff=priceDress*0.1;
            priceDress=priceDress-diff;

        }
        double total=(stables*priceDress)+decor;
        if(total>budgets)
        {
            double diff=total-budgets;
            System.out.println("Not enough money");
            System.out.printf("Wingard needs %.2f leva more.",diff);
        }
        else {
            double diff=budgets-total;
            System.out.println("Action");
            System.out.printf("Wingard starts with  %.2f leva left.",diff);
        }


    }
}
