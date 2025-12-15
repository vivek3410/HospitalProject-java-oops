package business.concretes;

import static entities.concretes.Complaints.complaintsList;
import static entities.concretes.Patients.patientsList;
import static entities.concretes.Priorities.prioritiesList;

import java.util.InputMismatchException;
import java.util.Scanner;

import application.console.concretes.Start;
import business.abstracts.MenuManager;
import business.abstracts.MenuService;
import core.Helpers.Slow;
import core.validations.InputValidator;
import entities.concretes.Complaints;
import entities.concretes.LastStatuses;
import entities.concretes.Patients;
import entities.concretes.Priorities;

public class PatientMenuManager extends MenuManager implements MenuService {

    // This section will be simplified when Generic Repository and Dependency Injection structures are learned!

    Scanner inp = new Scanner(System.in);
    Patients patients = new Patients();
    PatientManager patientManager = new PatientManager();
    Priorities priorities = new Priorities();

    Complaints complaints = new Complaints();
    LastStatuses lastStatuses = new LastStatuses();

    InputValidator inputValidator = new InputValidator();

    @Override
    public void getSelectionMenu() {

        priorities.fillPrioritiesList();
        complaints.fillComplaintList();
        lastStatuses.fillLastStatusList();
        patients.fillPatientsList();
        do {
            System.out.println();
            String message = "========== PATIENT MENU ==========\n";
            Slow.slowPrint(message, 10);
            System.out.println("Please select the type of operation you want to perform:");
            System.out.println("1-Add Patient");
            System.out.println("2-Remove Patient");
            System.out.println("3-All Patients List");
            System.out.println("4-Search by Complaint"); // (Headache, nausea, vomiting, Allergy)
            System.out.println("5-Search by Priority"); // (Emergency, Polyclinic, Routine)
            System.out.println("6-Search by ID Number"); // ID No, all past records
            System.out.println("7-Search by Appointment Number"); // Appointment no, only that record
            // System.out.println("8-Search by Gender"); // (Male, Female) // Will be implemented later
            System.out.println("9-Main Menu");
            System.out.println("0-EXIT");
            System.out.println("\nYour selection: ");

            int select = -1;

            try {
                select = inp.nextInt();
            } catch (InputMismatchException ie) {
                System.out.println("Please enter your selection from the menu numbers below");
                inp.nextLine();
                getSelectionMenu();
            }

            switch (select) {
                case 1:
                    addUser();
                    break;
                case 2:
                    patients.showUsers();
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
                    search(4);
                    break;
//                case 8:
//                    search(5); // Search by gender - structure will be adapted later
//                    break;
                case 9:
                    Start.start();
                    break;
                case 0:
                    String s = "Have a nice day, we wish you healthy days...";
                    Slow.slowPrint(s, 30);
                    System.exit(0);
                default:
                    System.out.println("You made an invalid entry!");
                    break;
            }
        } while (true);
    }

    @Override
    public void getUserList() {
        patients.showUsers();
    }

    @Override
    public void search(int choise) {

        String id = "0";
        int flag = 0;
        if (choise == 1) {

            System.out.println("Which complaint do you want to search by?");
            complaintsList.
                    forEach(t -> System.out.println(t.getId() + " --> " + t.getComplaint()));

            System.out.println("\nEnter the complaint Id: ");
            inp.nextLine();
            id = inputValidator.isNotNumeric();

            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "Appointment Code", "First Name", "Last Name", "ID NO", "Date of Birth", "Gender", "Priority", "Complaint", "Process Status");
            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "----------", "--------", "-----------", "-----", "------------", "--------", "--------", "-------", "------------");

            for (Patients w : patientsList) {
                if (w.getComplaint().getId() == Integer.parseInt(id)) {
                    flag++;
                    System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                            w.getId(), w.getFirstName(), w.getLastName(), w.getTcNo(), w.getBirthDate(),
                            w.getGender(), w.getPriority(), w.getComplaint(), w.getLastStatus());
                }
            }

        } else if (choise == 2) {
            System.out.println("Which priority do you want to search by?");
            prioritiesList.
                    forEach(t -> System.out.println(t.getId() + " --> " + t.getPriority()));

            System.out.println("\nEnter the priority Id: ");
            inp.nextLine();
            id = inputValidator.isNotNumeric();

            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "Appointment Code", "First Name", "Last Name", "ID NO", "Date of Birth", "Gender", "Priority", "Complaint", "Process Status");
            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "----------", "--------", "-----------", "-----", "------------", "--------", "--------", "-------", "------------");

            for (Patients w : patientsList) {
                if (w.getPriority().getId() == Integer.parseInt(id)) {
                    flag++;
                    System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                            w.getId(), w.getFirstName(), w.getLastName(), w.getTcNo(), w.getBirthDate(),
                            w.getGender(), w.getPriority(), w.getComplaint(), w.getLastStatus());
                }
            }

        } else if (choise == 3) {
            System.out.println("Which ID NO do you want to search by?");
            patientsList.
                    forEach(t -> System.out.println("ID No: " + t.getTcNo() + " --> " + t.getId() + " " +
                            t.getFirstName() + " " + t.getLastName() + " "));

            System.out.println("\nEnter the patient's ID NO: ");
            inp.nextLine();
            id = inputValidator.isNotNumeric();

            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "Appointment Code", "First Name", "Last Name", "ID NO", "Date of Birth", "Gender", "Priority", "Complaint", "Process Status");
            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "----------", "--------", "-----------", "-----", "------------", "--------", "--------", "-------", "------------");

            for (Patients w : patientsList) {
                if (w.getTcNo().equals(id)) {
                    flag++;
                    System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                            w.getId(), w.getFirstName(), w.getLastName(), w.getTcNo(), w.getBirthDate(),
                            w.getGender(), w.getPriority(), w.getComplaint(), w.getLastStatus());
                }
            }

        } else if (choise == 4) {
            System.out.println("Which appointment number do you want to search by?");
            patientsList.
                    forEach(t -> System.out.println("Appointment Code: " + t.getId() + " --> " +
                            t.getFirstName() + " " + t.getLastName() + " " + t.getTcNo()));

            System.out.println("\nEnter the appointment number: ");
            inp.nextLine();
            id = inp.next();

            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "Appointment Code", "First Name", "Last Name", "ID NO", "Date of Birth", "Gender", "Priority", "Complaint", "Process Status");
            System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                    "----------", "--------", "-----------", "-----", "------------", "--------", "--------", "-------", "------------");

            for (Patients w : patientsList) {
                if (w.getId().equals(id)) {
                    flag++;
                    System.out.printf("%-14s  %-15s  %-15s  %-14s  %-14s  %-9s  %-13s %-14s %-16s\n",
                            w.getId(), w.getFirstName(), w.getLastName(), w.getTcNo(), w.getBirthDate(),
                            w.getGender(), w.getPriority(), w.getComplaint(), w.getLastStatus());
                }
            }
        }

        System.out.println("------------------------------------------------------------------------------------------------");
        if (flag == 0) {
            System.out.println("You pressed the wrong key or no patient was found in the status you are looking for!");
        } else {
            System.out.println(flag + " patients found matching your search criteria...");
        }
    }

    @Override
    public void addUser() {
        System.out.println("Welcome to the patient adding menu...");
        patientManager.addPatientToList();
        this.getUserList();
    }

    @Override
    public void removeUser() {
        String select = "q";
        do {
            inp.nextLine(); // dummy
            System.out.println("Please enter the id of the patient you want to remove: ");
            String id = inp.nextLine().replaceAll("[^A-Z0-9]", "");

            Patients patientToDelete = Patients.getPatientById(id);
            if (patientToDelete == null) {
                System.out.println("You entered an invalid id!");
                System.out.println("Press 'Q' to return to the previous menu, or press any key to continue: ");
                select = inp.next();
            } else {
                System.out.println("Patient has been successfully deleted...");
                System.out.println(patientToDelete);
                patientsList.remove(patientToDelete);
                String message = "Our updated patients list:";
                Slow.slowPrint(message, 30);
                this.getUserList();
            }
        } while (!select.equalsIgnoreCase("q"));
    }
}
