// Malek Zeghari
import java.util.*;

public class Main {
    public static void main(String[] args) {
    Department emergencyDept = new Department("ABC123","EmergencyDept");
    Department operationRoom = new Department("DEF456","operationRoom");
    Department ICU = new Department("GHI789","ICU");

    EmergencyPatient patient1 = new EmergencyPatient("123", "Ahmad", 20 , "Broken Leg", emergencyDept, 100);
    EmergencyPatient patient2 = new EmergencyPatient("456", "Sara", 33 , "Stroke",operationRoom, 150);
    LongTermPatient patient3 = new LongTermPatient("789", "Omar", 55,"Cancer", ICU, 12, 50);

    ArrayList<PatientBase> patients = new ArrayList<>();
    patients.add(patient1);
    patients.add(patient2);
    patients.add(patient3);

    Doctor doctor1 = new Doctor("1001", "Mohammad", "Cardiologist", "PhD", 10000, 5,50,ICU);
    Doctor doctor2 = new Doctor("1002", "Manal", "Emergency", "Master", 5000, 8,25,emergencyDept);

    ArrayList<Doctor> doctors = new ArrayList<>();
    doctors.add(doctor1);
    doctors.add(doctor2);


    HospitalService S1 = new HospitalService("X-RAY",100 ,patients.get(0));
    HospitalService S2 = new HospitalService("LAB Test",70 ,patients.get(1));
    HospitalService S3 = new HospitalService("MRL",125 ,patients.get(2));

    ArrayList<HospitalService> hospitalServices = new ArrayList<>();
    hospitalServices.add(S1);
    hospitalServices.add(S2);
    hospitalServices.add(S3);


        System.out.println("------------------------------------------------------------");
        PatientBase thirdP = patients.get(2);
        generateBill(thirdP);

        System.out.println("------------------------------------------------------------");

        System.out.println("* Patients sorted by bill amount: ");
        for (int i = 0 ; i < patients.size(); i++){
            Collections.sort(patients);
            System.out.println("     " + (i+1) +"-Patient Name: "+patients.get(i).getName() + ", Patient Age: " +patients.get(i).getAge() +", Bill: "+patients.get(i).calculateBill() +"$");
        }

        System.out.println("------------------------------------------------------------");

        System.out.println("* Doctors sorted by Salary: ");
        sortDoctorsBySalary(doctors);
        for(int i = 0 ; i < doctors.size() ;i++){
            System.out.println("     " + (i+1) +"-Doctor Name:  "+doctors.get(i).getName()+", Department Name: " +doctors.get(i).getDepartment().getName() + ", Doctor Salary " + doctors.get(i).calculateSalary() +"$");
        }


        System.out.println("------------------------------------------------------------");

        System.out.println("* Total Sum of all Patients Bill");
        double total = calculateTotalPatientBill(patients);
        System.out.println("     -> "+ total +"$");
        System.out.println("------------------------------------------------------------");
    }

    public static void sortDoctorsBySalary(ArrayList<Doctor> doctors){
        Collections.sort(doctors);
    }

    public static double calculateTotalPatientBill(ArrayList<PatientBase> patients){
        double totalBill = 0.0;
        for(int i = 0 ; i < patients.size() ; i++){
            totalBill += patients.get(i).calculateBill();
        }
        return totalBill;
    }
        public static void generateBill(PatientBase patientBase){
        System.out.println("* Third Patient Bill:");
        System.out.println("\t -Patient Name: " +patientBase.getName() +"\n\t -Patient Id: "+ patientBase.getPatientId()+ "\n\t -Patient Bill: "+patientBase.calculateBill()+ "$");
    }
}
