package entities.concretes;

import java.util.ArrayList;
import java.util.List;

public class Complaints {

    private int id; //1,2,3
    private String complaint; // Headache, vomiting, nausea,...
    private List<Patients> patientsList = new ArrayList<>();
    public static List<Complaints> complaintsList = new ArrayList<>();

    public Complaints() {
    }

    public Complaints(int id, String complaint, List<Patients> patientsList) {
        this.id = id;
        this.complaint = complaint;
        this.patientsList = patientsList;
    }

    public Complaints(int id, String complaint) {
        this.id = id;
        this.complaint = complaint;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getComplaint() {
        return complaint;
    }

    public void setComplaint(String complaint) {
        this.complaint = complaint;
    }

    public List<Patients> getPatientsList() {
        return patientsList;
    }

    public void setPatientsList(List<Patients> patientsList) {
        this.patientsList = patientsList;
    }

    @Override
    public String toString() {
        return complaint;
    }

    public void fillComplaintList() {
        Complaints complaint1 = new Complaints(1, "Headache");
        Complaints complaint2 = new Complaints(2, "Vomiting");
        Complaints complaint3 = new Complaints(3, "Poisoning");
        Complaints complaint4 = new Complaints(4, "Heart Attack");
        Complaints complaint5 = new Complaints(5, "Trauma");
        Complaints complaint6 = new Complaints(6, "Injury");
        Complaints complaint7 = new Complaints(7, "Back Pain");
        Complaints complaint8 = new Complaints(8, "Chest Pain");
        Complaints complaint9 = new Complaints(9, "Inflammation");

        complaintsList.add(complaint1);
        complaintsList.add(complaint2);
        complaintsList.add(complaint3);
        complaintsList.add(complaint4);
        complaintsList.add(complaint5);
        complaintsList.add(complaint6);
        complaintsList.add(complaint7);
        complaintsList.add(complaint8);
        complaintsList.add(complaint9);
    }

    public static Complaints getComplaintById(int id) {
        for (Complaints w : complaintsList) {
            if (w.id == id) {
                return w;
            }
        }
        return null;
    }
}
