package Lesson3;

import java.util.Scanner;

public class SkiZone {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int sleeps=Integer.parseInt(scan.nextLine());
        String place= scan.nextLine();
        String review= scan.nextLine();
        double total=0;
        sleeps=sleeps-1;
        switch (place)
        {
            case "room for one person":
                total=sleeps*18;

                break;
            case "apartment":
                total=sleeps*25;
                if(sleeps<10)
                {
                    total=total-(total*0.3);
                } else if (sleeps<15) {

                    total=total-(total*0.35);
                }
                else{
                    total=total-(total*0.50);


                }                break;
            case "president apartment":
                total=sleeps*35;
                if(sleeps<10)
                {
                    total=total-(total*0.1);
                } else if (sleeps<15) {

                    total=total-(total*0.15);
                }
                else{
                    total=total-(total*0.2);


                }
                break;
        }
        if("positive".equals(review))
        {
            total=total+(total*0.25);
        }
        else if("negative".equals(review))
        {
            total=total-(total*0.1);
        }
        System.out.printf("%.2f",total);
    }
}
