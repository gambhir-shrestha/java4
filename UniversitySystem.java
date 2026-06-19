class Person {
    private String name;
    private String id;
    private static int totalPeople = 0;
    
    public Person(String name, String id) {
        this.name = name;
        this.id = id;
        totalPeople++;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public static int getTotalPeople() {
        return totalPeople;
    }
    
    public String getRoleDetails() {
        return "Name: " + name + "\nID: " + id;
    }
}
class Student extends Person {
    private String program;
    
    public Student(String name, String id, String program) {
        super(name, id);
        this.program = program;
    }
    
    public String getProgram() {
        return program;
    }
    
    public void setProgram(String program) {
        this.program = program;
    }
    
    @Override
    public String getRoleDetails() {
        return super.getRoleDetails() +
               "\nRole: Student" +
               "\nProgram: " + program +
               "\nStatus: Enrolled";
    }
}

class Teacher extends Person {
    private String subject;
    
    public Teacher(String name, String id, String subject) {
        super(name, id);
        this.subject = subject;
    }
    
    public String getSubject() {
        return subject;
    }
    
    public void setSubject(String subject) {
        this.subject = subject;
    }
    
    @Override
    public String getRoleDetails() {
        return super.getRoleDetails() +
               "\nRole: Teacher" +
               "\nSubject: " + subject +
               "\nStatus: Active Faculty";
    }
}

class Admin extends Person {
    private String department;
    
    public Admin(String name, String id, String department) {
        super(name, id);
        this.department = department;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    @Override
    public String getRoleDetails() {
        return super.getRoleDetails() +
               "\nRole: Administrator" +
               "\nDepartment: " + department +
               "\nStatus: Administrative Staff";
    }
}
public class UniversitySystem {
    public static void main(String[] args) {
        Person[] people = {
            new Student("Alice Johnson", "S001", "Computer Science"),
            new Teacher("Dr. Robert Smith", "T001", "Physics"),
            new Admin("Carol Williams", "A001", "Admissions")
        };
        
        System.out.println("🏛️ University People System 🏛️\n");
        for (Person person : people) {
            System.out.println(person.getRoleDetails());
        }
        
        System.out.println("Total People in System: " + Person.getTotalPeople());
    }
}