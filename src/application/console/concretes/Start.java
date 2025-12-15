package application.console.concretes;

import java.util.InputMismatchException;
import java.util.Scanner;

import business.concretes.AppointmentMenuManager;
import business.concretes.DoctorMenuManager;
import business.concretes.PatientMenuManager;
import core.Helpers.Slow;

public class Start {

    public static void start(){

        Scanner inp = new Scanner(System.in);

        DoctorMenuManager dmm = new DoctorMenuManager();
        PatientMenuManager pmm = new PatientMenuManager();
        AppointmentMenuManager apm = new AppointmentMenuManager();

        String s = "Have a nice day, we wish you healthy days...";

        int select = -1;

        do {
            System.out.println();
            String message = "========== WELCOME TO DEVKENT HOSPITAL APPLICATION ==========\n";
            Slow.slowPrint(message, 10);
            System.out.println("1-Doctor Menu Selection");
            System.out.println("2-Patient Menu Selection");
            System.out.println("3-Appointment Menu Selection");
            System.out.println("0-Exit");
            System.out.println("\nYour selection: ");

            try{
                select = inp.nextInt();
            }
            catch (InputMismatchException ie){
                System.out.println("Please enter your selection from the menu numbers below");
                start();
            }

            switch (select){
                case 1:
                    dmm.getSelectionMenu();
                    break;
                case 2:
                    pmm.getSelectionMenu();
                    break;
                case 3:
                    apm.getSelectionMenu();
                    break;
                case 0:
                    Slow.slowPrint(s, 30);
                    System.exit(0);
                    break;
                default:
                    System.out.println("You made an invalid entry!");
                    break;
            }
        } while(true);

    }

}
