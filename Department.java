// Malek Zeghari
import java.util.*;

public class Department {
    private String depatmentId;
    private String name;
    private List<Doctor> doctors = new ArrayList<>();
    private List<PatientBase> patients = new ArrayList<>();

    public Department() {
    }

    public Department(String depatmentId, String name) {
        this.depatmentId = depatmentId;
        this.name = name;
    }

    public String getDepatmentId() {
        return depatmentId;
    }

    public void setDepatmentId(String depatmentId) {
        this.depatmentId = depatmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public void setDoctors(List<Doctor> doctors) {
        this.doctors = doctors;
    }

    public List<PatientBase> getPatients() {
        return patients;
    }

    public void setPatients(List<PatientBase> patients) {
        this.patients = patients;
    }

    public void addDoctor(Doctor doctor){
        doctors.add(doctor);
    }
    public void addPatient(PatientBase patient){
        patients.add(patient);
    }

    @Override
    public String toString() {
        return "Department{" + "depatmentId='" + depatmentId + ", name='" + name + ", doctors=" + doctors + ", patients=" + patients + '}';
    }
}

