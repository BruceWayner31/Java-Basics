package lesson2;

import java.util.Scanner;

public class BonusPoints
{
    static void main() {
        Scanner scan = new Scanner(System.in);
        double points=Double.parseDouble(scan.nextLine());
        double bonus=0;
        if(points<=100)
        {
            bonus+=5;
        }
        else if(points>100&&points<1000)
        {
            bonus=points*0.2;
        }
        else if (points>1000)
        {
            bonus=points*0.1;
        }
        if(points%2==0)
        {
            bonus+=1;
        }
        if(points%10==5)
        {
            bonus+=2;
        }
        double total=bonus+points;
        System.out.printf("%.1f%n%.1f",bonus,total);
    }
}
