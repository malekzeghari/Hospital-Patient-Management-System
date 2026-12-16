// Malek Zeghari
public class Doctor implements Comparable<Doctor>{
    private String doctorId;
    private String name;
    private String specially;
    private String degree;
    private double baseSalary;
    private double overtimeHours;
    private double overtimeRate;
    private Department department;

    public Doctor() {
    }

    public Doctor(String doctorId, String name, String specially, String degree, double baseSalary, double overtimeHours, double overtimeRate, Department department) {
        this.doctorId = doctorId;
        this.name = name;
        this.specially = specially;
        this.degree = degree;
        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.overtimeRate = overtimeRate;
        this.department = department;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecially() {
        return specially;
    }

    public void setSpecially(String specially) {
        this.specially = specially;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(double overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public double getOvertimeRate() {
        return overtimeRate;
    }

    public void setOvertimeRate(double overtimeRate) {
        this.overtimeRate = overtimeRate;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public double calculateSalary(){
        double salary = this.baseSalary;
        if(degree.equalsIgnoreCase("Bachalor")){
             salary += (salary * 0.1);
        } else if (degree.equalsIgnoreCase("Master")) {
            salary += (salary * 0.2);
        } else if (degree.equalsIgnoreCase("PhD")) {
            salary += (salary * 0.3);
        }
        else{
            return 0;
        }
        return salary + calculateOvertimePay();
    }
    public double calculateOvertimePay(){
        return this.getOvertimeHours() * this.getOvertimeRate();
    }
    @Override
    public int compareTo(Doctor o){
        if(calculateSalary() > o.calculateSalary())
            return 1;
        else if (calculateSalary() < o.calculateSalary())
            return -1;
        else
            return 0;
    }

    @Override
    public String toString() {
        return "Doctor{" + "doctorId='" + doctorId + ", name='" + name + ", specially='" + specially +", degree='" + degree +", baseSalary=" + baseSalary + ", overtimeHours=" + overtimeHours + ", overtimeRate=" + overtimeRate + ", department=" + department + '}';
    }
}


