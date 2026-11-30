package SwitchCases;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Scanner;

public class Question3 {
    void main() throws IOException {
Scanner sc= new Scanner(System.in);
Object obj = null;
        switch (obj) {
            case String s ->System.out.println(s.toUpperCase());
           case Integer i -> System.out.println(i+10);
           case null->System.out.println("Object is null");
            default -> throw new IllegalStateException("Unexpected value: " + obj);
        }
    }
}
