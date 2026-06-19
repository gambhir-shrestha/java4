class Patient {
    private String name;
    private int age;
    
    public Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getTreatmentPlan() {
        return "Standard treatment plan for " + name;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Plan: " + getTreatmentPlan());
    }
}

class InPatient extends Patient {
    private String roomNumber;
    
    public InPatient(String name, int age, String roomNumber) {
        super(name, age);
        this.roomNumber = roomNumber;
    }
    
    public String getRoomNumber() {
        return roomNumber;
    }
    
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    @Override
    public String getTreatmentPlan() {
        return "Inpatient treatment plan for " + getName() + 
               " - Room " + roomNumber + 
               " - Includes daily checkups and medication";
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Room Number: " + roomNumber);
    }
}

class OutPatient extends Patient {
    private String appointmentDate;
    
    public OutPatient(String name, int age, String appointmentDate) {
        super(name, age);
        this.appointmentDate = appointmentDate;
    }
    
    public String getAppointmentDate() {
        return appointmentDate;
    }
    
    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
    
    @Override
    public String getTreatmentPlan() {
        return "Outpatient treatment plan for " + getName() + 
               " - Appointment on " + appointmentDate + 
               " - Includes consultation and follow-up";
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Appointment Date: " + appointmentDate);
    }
}

public class HospitalRecords {
    public static void main(String[] args) {
        Patient[] patients = {
            new InPatient("John Smith", 65, "A-101"),
            new OutPatient("Mary Johnson", 45, "2024-02-15")
        };
        
        System.out.println("Hospital Patient Records:\n");
        for (Patient patient : patients) {
            patient.displayInfo();
            
        }
    }
}