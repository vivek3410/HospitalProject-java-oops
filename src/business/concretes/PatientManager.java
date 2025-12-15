package business.concretes;

import static entities.concretes.Complaints.complaintsList;
import static entities.concretes.Patients.patientsList;
import static entities.concretes.Priorities.prioritiesList;

import java.util.Scanner;

import core.Helpers.Gender;
import core.Helpers.IdMaker;
import core.validations.DateValidator;
import core.validations.NameValidator;
import core.validations.TcNoValidator;
import entities.concretes.Complaints;
import entities.concretes.LastStatuses;
import entities.concretes.Patients;
import entities.concretes.Priorities;

public class PatientManager implements IdMaker {

    Scanner inp = new Scanner(System.in);

    Patients patients = new Patients();

    // Validations
    NameValidator nameValidator = new NameValidator();
    TcNoValidator tcNoValidator = new TcNoValidator();
    DateValidator dateValidator = new DateValidator();

    private static int patientIdCounter = 1005;

    @Override
    public String idMaker(String number) {
        patientIdCounter++;
        String suffix = "HT";
        number = number.substring(number.length() - 3);

        return suffix + patientIdCounter + number;
    }

    void addPatientToList() {
        System.out.println("Please enter the first name of the patient you want to add: ");
        patients.setFirstName(nameValidator.isValidFirstName());

        System.out.println("Please enter the last name of the patient you want to add: ");
        patients.setLastName(nameValidator.isValidFirstName());

        System.out.println("Please enter the ID number of the patient you want to add: ");
        patients.setTcNo(tcNoValidator.getValidTcNumber());

        System.out.println("Please enter the patient's date of birth: ");
        patients.setBirthDate(dateValidator.getValidDate());

        System.out.println("Please enter the patient's gender (1: Male, 2: Female): ");
        patients.setGender(Gender.getGender(inp.nextInt()));

        System.out.println("Please enter the patient's priority status: ");
        prioritiesList.
                forEach(t -> System.out.println("Id: " + t.getId() + " --> " + t.getPriority()));

        System.out.println("\nEnter the priority id: ");
        inp.nextLine();
        String priorityId = inp.nextLine().replaceAll("[^0-9]", "");

        Priorities priotity = Priorities.
                getPrioritiesById(Integer.parseInt(priorityId));
        if (priotity == null) {
            System.out.println("You entered an invalid id!");
            System.out.println("Please try again...");
            addPatientToList();
        }
        patients.setPriority(priotity);

        System.out.println("Please enter the patient's complaint type: ");
        complaintsList.
                forEach(t -> System.out.println("Id: " + t.getId() + " --> " + t.getComplaint()));

        System.out.println("\nEnter the complaint id: ");
        String complaintId = inp.nextLine().replaceAll("[^0-9]", "");

        Complaints complaints = Complaints.
                getComplaintById(Integer.parseInt(complaintId));
        if (complaints == null) {
            System.out.println("You entered an invalid id!");
            System.out.println("Please try again...");
            addPatientToList();
        }
        patients.setComplaint(complaints);

//        System.out.println("Please enter the patient's processing status: "); // Patient's last status will be checked later!
//        lastStatusesList.
//                forEach(t -> System.out.println("Id: " + t.getId() + " --> " + t.getLastStatus()));
//
//
//        System.out.println("\nEnter the process id: ");
//        String lastStatusId = inp.nextLine().replaceAll("[^0-9]", "");
//
//        LastStatuses lastStatuses = LastStatuses.
//                getLastStatusById(Integer.parseInt(lastStatusId));
//        if (lastStatuses == null) {
//            System.out.println("You entered an invalid process id!");
//            System.out.println("Please try again...");
//            addPatientToList();
//        }
//        patients.setLastStatus(lastStatuses);

        patients.setPriority(priotity);
        patients.setComplaint(complaints);
        patients.setLastStatus(LastStatuses.getLastStatusById(1));
        patients.setId(idMaker(String.valueOf(patientIdCounter)));

        Patients newPatient = new Patients(patients.getId(), patients.getFirstName(), patients.getLastName(), patients.getTcNo(), patients.getBirthDate(), patients.getGender(), patients.getPriority(), patients.getComplaint(), patients.getLastStatus());
        patientsList.add(newPatient);
        System.out.println("Patient has been added successfully...");
        System.out.println(newPatient);
    }
}
