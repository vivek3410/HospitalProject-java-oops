package entities.concretes;

import java.util.ArrayList;
import java.util.List;

import entities.abstracts.Users;

public class Doctors extends Users {

    private Titles title;
    private Branches branch;
    private DoctorSituation doctorSituation;

    public static List<Doctors> doctorsList = new ArrayList<>();

    public Doctors() {

    }

    public Doctors(Titles title, Branches branch, DoctorSituation doctorSituation) {
        this.title = title;
        this.branch = branch;
        this.doctorSituation = doctorSituation;
    }

    public Doctors(String id, String firstName, String lastName, Titles title, Branches branch, DoctorSituation doctorSituation) {
        super(id, firstName, lastName);
        this.title = title;
        this.branch = branch;
        this.doctorSituation = doctorSituation;
    }

    public Titles getTitle() {
        return title;
    }

    public void setTitle(Titles title) {
        this.title = title;
    }

    public Branches getBranch() {
        return branch;
    }

    public void setBranch(Branches branch) {
        this.branch = branch;
    }

    public DoctorSituation getDoctorSituation() {
        return doctorSituation;
    }

    public void setDoctorSituation(DoctorSituation doctorSituation) {
        this.doctorSituation = doctorSituation;
    }

    @Override
    public String toString() {
        return
                "id=" + super.getId() +
                        ", first name=" + super.getFirstName() +
                        ", last name=" + super.getLastName() +
                        ", title=" + title +
                        ", first name=" + super.getFirstName() +
                        ", last name=" + super.getLastName() +
                        ", title=" + title +
                        ", branch=" + branch +
                        ", doctor status=" + doctorSituation;
    }

    // On Leave, In Surgery, Available, In Examination

    public void fillDoctorList() {

        Doctors doctor1 = new Doctors("DR500111", "Ayhan", "Kaya", Titles.getTitleById(10), Branches.getBranchById(101), DoctorSituation.getDoctorSituationById(22));
        Doctors doctor2 = new Doctors("DR501222", "Selma", "Can", Titles.getTitleById(10), Branches.getBranchById(102), DoctorSituation.getDoctorSituationById(22));
        Doctors doctor3 = new Doctors("DR502333", "Kerim", "Atilgan", Titles.getTitleById(11), Branches.getBranchById(103), DoctorSituation.getDoctorSituationById(22));
        Doctors doctor4 = new Doctors("DR503444", "Selim", "Uygun", Titles.getTitleById(12), Branches.getBranchById(104), DoctorSituation.getDoctorSituationById(23));
        Doctors doctor5 = new Doctors("DR504555", "Fatma", "Tasdemir", Titles.getTitleById(13), Branches.getBranchById(100), DoctorSituation.getDoctorSituationById(21));
        Doctors doctor6 = new Doctors("DR504556", "Kaya", "Tas", Titles.getTitleById(13), Branches.getBranchById(102), DoctorSituation.getDoctorSituationById(20));
        doctorsList.add(doctor1);
        doctorsList.add(doctor2);
        doctorsList.add(doctor3);
        doctorsList.add(doctor4);
        doctorsList.add(doctor5);
        doctorsList.add(doctor6);
    }

    @Override
    public void showUsers() {
        System.out.println();
        System.out.println("////////////////////////////////////// DOCTOR LIST \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ \n");
        System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n", "Doctor Code", "Doctor Name", "Doctor Surname", "Title", "Branch", "Doctor Status");
        System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n", "------------", "-------------", "---------------", "-----------------", "---------------", "-------------");
        for (Doctors w : doctorsList) {
            System.out.printf("%-13s  %-15s  %-15s  %-17s  %-15s  %-12s \n", w.getId(), w.getFirstName(), w.getLastName(), w.getTitle(), w.getBranch(), w.getDoctorSituation());
        }
        System.out.println();
    }

    public static Doctors getDoctorById(String id){
        for (Doctors w:doctorsList){
            if (w.getId().equals(id)){
                return w;
            }
        }
        return null;
    }

}
