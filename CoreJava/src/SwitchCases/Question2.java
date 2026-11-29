package SwitchCases;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.DayOfWeek;
import java.util.Scanner;

public class Question2 {
    void main() throws Exception{
        DayOfWeek day  = DayOfWeek.SATURDAY;
        String dayType  = switch (day){
            case SUNDAY ->  "Sunday";
            case MONDAY -> "Monday";
            case TUESDAY -> "Tuesday";
            case WEDNESDAY -> "Wednesday";
            case THURSDAY -> "Thursday";
            case FRIDAY -> "Friday";
            case SATURDAY -> "Saturday";
                default -> null;
        };
IO.println(dayType);

    }
}
