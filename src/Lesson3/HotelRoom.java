package Lesson3;

import java.util.Scanner;

public class HotelRoom
        {
            static void main() {
                Scanner scan = new Scanner(System.in);
            String month= scan.nextLine();
            int night=Integer.parseInt(scan.nextLine());
            double studio=0;
            double apart=0;
            switch (month)
            {
                case "May","October":
                    studio=night*50;
                    apart=night*65;
                    if(night>7&&night<14)
                    {
                        studio=studio-(studio*0.05);
                    }
                    else if(night>14)
                    {
                        studio=studio-(studio*0.3);
                    }

                break;
                case "June","September":
                    studio=night*75.20;
                    apart=night*68.70;
                    if(night>14)
                    {
                        studio=studio-(studio*0.2);
                    }

                    break;
                case "July","August":
                    studio=night*76;
                    apart=night*77;


                    break;
            }
            if(night>14)
            {
                apart=apart-(apart*0.1);
            }

                System.out.printf("Apartment: %.2f lv.%nStudio: %.2f lv.",apart,studio);
           }
}
