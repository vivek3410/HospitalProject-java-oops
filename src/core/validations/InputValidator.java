package core.validations;

import java.util.Scanner;

public class InputValidator {

    boolean isDigit;
    Scanner scan = new Scanner(System.in);

    public String isNotNumeric() {

        do {
            String value = scan.next().trim();
            value = value.replaceAll("[^0-9]", "");

            isDigit = false;

            if (!value.isEmpty()) {

                return value;

            } else {

                System.out.println("You cannot enter characters other than digits...");
                System.out.println("Please try again: ");

                isDigit = true;

            }
        } while (true);
    }
}
