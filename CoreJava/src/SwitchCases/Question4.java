package SwitchCases;

import java.io.IOException;
import java.util.Scanner;

public class Question4 {
    void main() {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            if(n>=7){
                n%=7;
            }
            switch (n) {
                case 0 -> System.out.println("Sunday");
                case 1 -> System.out.println("Monday");
                case 2 -> System.out.println("Tuesday");
                case 3 -> System.out.println("Wednesday");
                case 4 -> System.out.println("Thursday");
                case 5 -> System.out.println("Friday");
                case 6 -> System.out.println("Saturday");
                default -> System.out.println("Input is null");
            }
        }
    }
}
