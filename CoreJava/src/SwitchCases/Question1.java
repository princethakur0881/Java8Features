package SwitchCases;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

public class Question1 {
    //new features of switch cases in the Java17
    void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int num = Integer.parseInt(br.readLine());
      switch (num) {
          case 1->System.out.println("1");
          case 2->System.out.println("2*2*2*2");
          case 3->System.out.println("3");
          case 4->System.out.println("4");
          case 5->System.out.println("5");
          default ->
              System.out.println("Not a Number ");

        }

    }
}
