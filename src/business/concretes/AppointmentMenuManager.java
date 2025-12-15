package business.concretes;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import application.console.concretes.Start;
import business.abstracts.AppointmentService;
import business.abstracts.MenuManager;
import core.Helpers.Slow;
import entities.concretes.Appointment;

public class AppointmentMenuManager extends MenuManager implements AppointmentService {

    Scanner inp = new Scanner(System.in);

    Appointment appointment;

    @Override
    public void getSelectionMenu() {

        do {
            System.out.println();
            String message = "========== APPOINTMENT MENU ==========\n";
            Slow.slowPrint(message, 30);
            System.out.println("Please select the type of operation you want to perform:");
            System.out.println("1-Find Appointment");
            System.out.println("2-Cancel Appointment");
            System.out.println("3-List of All Appointments");
            System.out.println("4-List of Completed Appointments");
            System.out.println("5-List of Cancelled Appointments");
            System.out.println("6-List of Ongoing Appointments");
            System.out.println("7-Main Menu");
            System.out.println("0-EXIT");
            System.out.println("\nYour selection: ");

            int select = -1;

            try {
                select = inp.nextInt();
            } catch (InputMismatchException ime) {
                System.out.println("Please enter your selection from the menu numbers below");
                inp.nextLine();
                getSelectionMenu();
            }

            switch (select) {
                case 1:

                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                case 7:
                    Start.start();
                    break;
                case 0:
                    String s = "Have a nice day, we wish you healthy days...";
                    Slow.slowPrint(s, 30);
                    System.exit(0);
            }
        } while (true);
    }

    @Override
    public Appointment createAppointment() {
        return null;
    }

    @Override
    public Appointment getAppointment(String id) {
        return null;
    }

    @Override
    public Appointment cancelAppointment(String id) {
        return null;
    }

    @Override
    public List<Appointment> getAllAppointmentsList() {
        return null;
    }

    @Override
    public List<Appointment> getCompletedAppointmentsList() {
        return null;
    }

    @Override
    public List<Appointment> getContinuingAppointmentsList() {
        return null;
    }

}
