class Student {
    private String name;
    private int rollNumber;
    private double[] marks;
    
    public Student(String name, int rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getRollNumber() {
        return rollNumber;
    }
    
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
    
    public double[] getMarks() {
        return marks;
    }
    
    public void setMarks(double[] marks) {
        this.marks = marks;
    }
    
    public double calculateAverage() {
        if (marks == null || marks.length == 0) {
            return 0;
        }
        
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / marks.length;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Average Marks: " + calculateAverage());
    }
}

class GraduateStudent extends Student {
    private String thesisTopic;
    
    public GraduateStudent(String name, int rollNumber, double[] marks, String thesisTopic) {
        super(name, rollNumber, marks);
        this.thesisTopic = thesisTopic;
    }
    
    public String getThesisTopic() {
        return thesisTopic;
    }
    
    public void setThesisTopic(String thesisTopic) {
        this.thesisTopic = thesisTopic;
    }
    
    public void printThesisTitle() {
        System.out.println("Thesis Topic: " + thesisTopic);
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        printThesisTitle();
    }
}
public class GradeBook {
    public static void main(String[] args) {
        Student undergrad = new Student("John Doe", 101, new double[]{85, 90, 78, 92});
        GraduateStudent grad = new GraduateStudent(
            "Jane Smith", 
            201, 
            new double[]{88, 95, 90}, 
            "Advanced Java Programming: Security and Performance"
        );
        
        System.out.println("Undergraduate Student:");
        undergrad.displayInfo();
        System.out.println();
        
        System.out.println("Graduate Student:");
        grad.displayInfo();
    }
}