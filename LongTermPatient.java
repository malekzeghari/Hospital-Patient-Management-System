// Malek Zeghari
public class LongTermPatient extends PatientBase{
    private int daysAdmitted;
    private double dailyRate;

    public LongTermPatient() {
    }
    public LongTermPatient(String patientId, String name, int age, String medicalHistory, Department department, int daysAdmitted, double dailyRate) {
        super(patientId, name, age, medicalHistory, department);
        this.daysAdmitted = daysAdmitted;
        this.dailyRate = dailyRate;
    }

    public int getDaysAdmitted() {
        return daysAdmitted;
    }

    public void setDaysAdmitted(int daysAdmitted) {
        this.daysAdmitted = daysAdmitted;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }
    @Override
    public double calculateBill() {
        double totalServicesCosts = 0.0;
        for (int i = 0 ; i < getServices().size(); i++){
            HospitalService service = getServices().get(i);
            totalServicesCosts += service.getServiceCost();
        }
        return (( getDaysAdmitted() * getDailyRate() + totalServicesCosts ) * (1 + Billable.TAX_RATE) );
    }

}
