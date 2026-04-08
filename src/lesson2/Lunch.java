package lesson2;

import java.util.Scanner;

public class Lunch {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name= scan.nextLine();
        double episodetime=Double.parseDouble(scan.nextLine());
        double lunchtime=Double.parseDouble(scan.nextLine());

        double eating=(lunchtime)*0.125;
        double resting=lunchtime*0.25;
        double sum=eating+resting;
        lunchtime=lunchtime-sum;
        if(lunchtime>=episodetime)
        {
            double diff=lunchtime-episodetime;
            System.out.printf("You have enough time to watch %s and left with %.0f minutes free time",name,diff);
        }
        else{
            double diff=episodetime-lunchtime;
            System.out.printf("You don't have enough time to watch %s, you need %.0f more minutes.",name,diff);
        }
    }
}
