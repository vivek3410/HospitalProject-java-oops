package business.concretes;

import static entities.concretes.Branches.branchesList;
import static entities.concretes.DoctorSituation.situationList;
import static entities.concretes.Doctors.doctorsList;
import static entities.concretes.Titles.titlesList;

import java.util.InputMismatchException;
import java.util.Scanner;

import application.console.concretes.Start;
import business.abstracts.MenuManager;
import business.abstracts.MenuService;
import core.Helpers.Slow;
import core.validations.InputValidator;
import entities.concretes.Branches;
import entities.concretes.DoctorSituation;
import entities.concretes.Doctors;
import entities.concretes.Titles;

public class DoctorMenuManager extends MenuManager implements MenuService {

    // This section will be simplified when Generic Repository and Dependency Injection structures are learned!

    Scanner inp = new Scanner(System.in);

    Doctors doctors = new Doctors();
    DoctorManager doctorManager = new DoctorManager();
    Titles titles = new Titles();
    public static Branches branches = new Branches();
    DoctorSituation doctorSituation = new DoctorSituation();

    InputValidator inputValidator = new InputValidator();

    @Override
    public void getSelectionMenu() {

        titles.fillTitles();
        branches.fillBranchList();
        doctorSituation.fillSituation();
        doctors.fillDoctorList();

        do {
            System.out.println();
            String message = "========== DOCTOR MENU ==========\n";
            Slow.slowPrint(message, 30);
            System.out.println("Please select the type of operation you want to perform:");
            System.out.println("1-Add Doctor");
            System.out.println("2-Remove Doctor");
            System.out.println("3-All Doctors List");
            System.out.println("4-Search by Status"); // (On Leave, In Surgery, Available, In Examination)
            System.out.println("5-Search by Branch"); // (Cardiology, Gastrology, ENT)
            System.out.println("6-Search by Title"); // (General Practitioner, Specialist, Surgeon)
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
                    addUser();
                    break;
                case 2:
                    System.out.println("Welcome to the doctor removal menu...");
                    doctors.showUsers();
                    removeUser();
                    break;
                case 3:
                    this.getUserList();
                    break;
                case 4:
                    search(1);
                    break;
                case 5:
                    search(2);
                    break;
                case 6:
                    search(3);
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
    public void getUserList() {
        doctors.showUsers();
    }

    @Override
    public void search(int choise) {

        String id = "0";
        int flag = 0;

        if (choise == 1) {

            System.out.println("Which doctor status do you want to search by?");
            situationList.
                    stream().
                    forEach(t -> System.out.println("Id: " + t.getId() + " --> " + t.getSituation()));

            System.out.println("\nEnter the status id: ");
            inp.nextLine();
            id = inputValidator.isNotNumeric();

            System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                    "Doctor Code", "First Name", "Last Name", "Title", "Branch", "Doctor Status");
            System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                    "------------", "--------", "------------", "-----", "-----", "-----------");

            for (Doctors w : doctorsList) {
                if (w.getDoctorSituation().getId() == Integer.parseInt(id)) {
                    flag++;
                    System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                            w.getId(), w.getFirstName(), w.getLastName(), w.getTitle(), w.getBranch(), w.getDoctorSituation());
                }
            }

        } else if (choise == 2) {
            inp.nextLine();
            System.out.println("Which branch do you want to search by?");
            branchesList.
                    stream().
                    forEach(t -> System.out.println("Id:" + t.getId() + " --> " + t.getBranch()));

            System.out.println("\nEnter the branch id: ");
            id = inputValidator.isNotNumeric();

            System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                    "Doctor Code", "First Name", "Last Name", "Title", "Branch", "Doctor Status");
            System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                    "------------", "--------", "------------", "-----", "-----", "-----------");

            for (Doctors w : doctorsList) {
                if (w.getBranch().getId() == Integer.parseInt(id)) {
                    flag++;
                    System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                            w.getId(), w.getFirstName(), w.getLastName(), w.getTitle(), w.getBranch(), w.getDoctorSituation());
                }
            }

        } else if (choise == 3) {
            inp.nextLine();

            System.out.println("Which title do you want to search by?");
            titlesList.
                    stream().
                    forEach(t -> System.out.println("Id:" + t.getId() + " --> " + t.getTitle()));

            System.out.println("\nEnter the title id: ");
            id = inputValidator.isNotNumeric();

            System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                    "Doctor Code", "First Name", "Last Name", "Title", "Branch", "Doctor Status");
            System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                    "------------", "--------", "------------", "-----", "-----", "-----------");

            for (Doctors w : doctorsList) {
                if (w.getTitle().getId() == Integer.parseInt(id)) {
                    flag++;
                    System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n",
                            w.getId(), w.getFirstName(), w.getLastName(), w.getTitle(), w.getBranch(), w.getDoctorSituation());
                }
            }
        }
        System.out.println("------------------------------------------------------------------------------------------------");
        if (flag == 0) {
            System.out.println("You pressed the wrong key or no doctor was found in the status you are looking for!");
        } else {
            System.out.println(flag + " doctors found matching your search criteria...");
        }
    }

    @Override
    public void addUser() {
        System.out.println("Welcome to the doctor adding menu...");
        doctorManager.addDoctorToList();
        this.getUserList();
    }

    @Override
    public void removeUser() {
        String select = "q";
        do {
            inp.nextLine(); // dummy
            System.out.println("Please enter the id of the doctor you want to remove: ");
            String id = inp.nextLine().replaceAll("[^A-Z0-9]", "");

            Doctors doctorToDelete = Doctors.getDoctorById(id);
            if (doctorToDelete == null) {
                System.out.println("You entered an invalid id!");
                System.out.println("Press 'Q' to return to the previous menu, or press any key to continue: ");
                select = inp.next();
            } else {
                System.out.println("Doctor has been successfully deleted...");
                System.out.println(doctorToDelete);
                doctorsList.remove(doctorToDelete);

                String message = "Our updated doctors list:";
                Slow.slowPrint(message, 30);
                this.getUserList();
            }
        } while (!select.equalsIgnoreCase("q"));

    }

}
