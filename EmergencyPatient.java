// Malek Zeghari
public class EmergencyPatient extends PatientBase {
    private double emergencyFee;

    public EmergencyPatient() {
    }

    public EmergencyPatient(String patientId, String name, int age, String medicalHistory, Department department, double emergencyFee) {
        super(patientId, name, age, medicalHistory, department);
        this.emergencyFee = emergencyFee;
    }

    public double getEmergencyFee() {
        return emergencyFee;
    }

    public void setEmergencyFee(double emergencyFee) {
        this.emergencyFee = emergencyFee;
    }

    @Override
    public double calculateBill() {
        double totalServicesCost =0.0;
        for(int i = 0 ; i < getServices().size(); i++){
                HospitalService service = getServices().get(i);
            totalServicesCost += service.getServiceCost();
        }
        return ( (getEmergencyFee() + totalServicesCost) *  ( 1 + Billable.TAX_RATE ));
    }
}
