package core.Helpers;

import java.util.InputMismatchException;

public class Gender {

    public static String getGender(int id) {

        // System.out.println("Please enter your gender (1: Male, 2: Female)");

        String response = "";

        try {
            if (id == 1) {
                response = "Male";
            } else if (id == 2) {
                response = "Female";
            } else {
                response = "Other";
            }

        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number");
            // scanner.nextInt();
        }

        return response;
    }
}
