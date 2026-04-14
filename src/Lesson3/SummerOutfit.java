package Lesson3;

import java.util.Scanner;

public class SummerOutfit
{
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int gradus=Integer.parseInt(scan.nextLine());
        String time= scan.nextLine();
        String outfit=" ";
        String shoes=" ";

        if("Morning".equals(time))
        {
            if(10<=gradus&&gradus<=18)
            {
                outfit="Sweatshirt";
                shoes="Sneakers";

            }
            else if (18<gradus&&gradus<=24)
            {
                outfit="Shirt";
                shoes="Moccasins";
            }
            else
            {
                outfit="T-Shirt";
                shoes="Sandals";
            }

        }
       else if("Afternoon".equals(time))
        {
            if(10<=gradus&&gradus<=18)
            {
                outfit="Shirt";
                shoes="Moccasins";

            }
            else if (18<gradus&&gradus<=24)
            {
                outfit="T-Shirt";
                shoes="Sandals";
            }
            else
            {
                outfit="Swim Suit";
                shoes="Barefoot";
            }

        }
       else if("Evening".equals(time))
        {
            if(10<=gradus&&gradus<=18)
            {
                outfit="Shirt";
                shoes="Moccasins";

            }
            else if (18<gradus&&gradus<=24)
            {
                outfit="Shirt";
                shoes="Moccasins";
            }
            else
            {
                outfit="Shirt";
                shoes="Moccasins";
            }
        }
        System.out.printf("It's %d degrees, get your %s and %s.",gradus,outfit,shoes);

    }
}
