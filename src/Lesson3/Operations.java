package Lesson3;

import java.util.Scanner;

public class Operations {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int a=Integer.parseInt(scan.nextLine());
        int b=Integer.parseInt(scan.nextLine());
        String operation= scan.nextLine();
        double result=0;
        switch (operation)
        {
            case "+":
                result=a+b;
                if(result%2==0)
                {
                    System.out.printf("%d + %d = %.0f - even",a,b,result);
                }
                else {
                    System.out.printf("%d + %d = %.0f - odd",a,b,result);
                }

                break;
            case "-":
                result=a-b;
                if(result%2==0)
                {
                    System.out.printf("%d - %d = %.0f - even",a,b,result);
                }
                else {
                    System.out.printf("%d - %d = %.0f - odd",a,b,result);
                }
                break;
            case "*":
                result=a*b;
                if(result%2==0)
                {
                    System.out.printf("%d * %d = %.0f - even",a,b,result);
                }
                else {
                    System.out.printf("%d * %d = %.0f - odd",a,b,result);
                }
                break;
            case "/":

                if(b==0)
                {
                    System.out.printf("Cannot divide %d by zero",a);
                }
                else{
                        result= (double) a /b;
                System.out.printf("%d / %d = %.2f",a,b,result);
                 }
                break;
            case "%":
                if(b==0)
                {
                    System.out.printf("Cannot divide %d by zero",a);
                }
                else{
                    result=a%b;
                    System.out.printf("%d %% %d = %.0f",a,b,result);
                }
                break;
        }
    }
}
