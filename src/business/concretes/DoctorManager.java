package business.concretes;

import static entities.concretes.Branches.branchesList;
import static entities.concretes.Doctors.doctorsList;
import static entities.concretes.Titles.titlesList;

import java.util.Scanner;

import core.Helpers.IdMaker;
import core.validations.NameValidator;
import core.validations.TcNoValidator;
import entities.concretes.Branches;
import entities.concretes.DoctorSituation;
import entities.concretes.Doctors;
import entities.concretes.Titles;

public class DoctorManager implements IdMaker {

    Scanner inp = new Scanner(System.in);

    Doctors doctors = new Doctors();

    // Validations
    NameValidator nameValidator = new NameValidator();
    TcNoValidator tcNoValidator = new TcNoValidator();

    private static int drIdCounter = 557;

    @Override
    public String idMaker(String number) {
        drIdCounter++;
        String suffix = "DR";
        number = number.substring(number.length() - 3);

        return suffix + drIdCounter + number;
    }

    void addDoctorToList() {
        System.out.println("Please enter the first name of the doctor you want to add: ");
        doctors.setFirstName(nameValidator.isValidFirstName());

        System.out.println("Please enter the last name of the doctor you want to add: ");
        doctors.setLastName(nameValidator.isValidFirstName());

        System.out.println("Please enter the ID number of the doctor you want to add: ");
        String tc = tcNoValidator.getValidTcNumber();

//        System.out.println("Please enter the date of birth of the doctor you want to add: "); // can be added
        System.out.println("Please select the title of the doctor you want to add: ");
        titlesList.forEach(t -> System.out.println("Id: " + t.getId() + " --> " + t.getTitle()));

        System.out.println("\nEnter the title id: ");
        String titleId = inp.nextLine().replaceAll("[^0-9]", "");

        Titles title = Titles.getTitleById(Integer.parseInt(titleId));
        if (title == null) {
            System.out.println("You entered an invalid id!");
            System.out.println("Please try again...");
            addDoctorToList();
        }
        doctors.setTitle(title);
        System.out.println("Please select the branch of the doctor you want to add: ");
        branchesList.forEach(t -> System.out.println("Id: " + t.getId() + " --> " + t.getBranch()));

        System.out.println("\nEnter the branch id: ");
        String branchId = inp.nextLine().replaceAll("[^0-9]", "");
        Branches branch = Branches.getBranchById(Integer.parseInt(branchId));
        if (branch == null) {
            System.out.println("You entered an invalid id!");
            System.out.println("Please try again...");
            addDoctorToList();
        }
        doctors.setBranch(branch);
        doctors.setDoctorSituation(DoctorSituation.getDoctorSituationById(22));
        doctors.setId(idMaker(tc));

        Doctors newDoctor = new Doctors(doctors.getId(), doctors.getFirstName(), doctors.getLastName(), doctors.getTitle(), doctors.getBranch(), doctors.getDoctorSituation());
        doctorsList.add(newDoctor);
        System.out.println("Doctor has been added successfully...");
        System.out.println(newDoctor);

    }

}
