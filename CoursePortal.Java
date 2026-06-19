class Course {
    private String title;
    private int duration; // in hours
    private String instructor;
    private static int totalCourses = 0;
    
    public Course(String title, int duration, String instructor) {
        this.title = title;
        this.duration = duration;
        this.instructor = instructor;
        totalCourses++;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    public String getInstructor() {
        return instructor;
    }
    
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
    
    public static int getTotalCourses() {
        return totalCourses;
    }
    
    public String getCourseInfo() {
        return "Title: " + title + 
               "\nDuration: " + duration + " hours" +
               "\nInstructor: " + instructor;
    }
}

class LiveCourse extends Course {
    private String scheduleTime;
    
    public LiveCourse(String title, int duration, String instructor, String scheduleTime) {
        super(title, duration, instructor);
        this.scheduleTime = scheduleTime;
    }
    
    public String getScheduleTime() {
        return scheduleTime;
    }
    
    public void setScheduleTime(String scheduleTime) {
        this.scheduleTime = scheduleTime;
    }
    
    @Override
    public String getCourseInfo() {
        return super.getCourseInfo() +
               "\nType: Live Course" +
               "\nSchedule: " + scheduleTime +
               "\n* Live attendance required *";
    }
}
class RecordedCourse extends Course {
    private int videoCount;
    
    public RecordedCourse(String title, int duration, String instructor, int videoCount) {
        super(title, duration, instructor);
        this.videoCount = videoCount;
    }
    
    public int getVideoCount() {
        return videoCount;
    }
    
    public void setVideoCount(int videoCount) {
        this.videoCount = videoCount;
    }
    
    @Override
    public String getCourseInfo() {
        return super.getCourseInfo() +
               "\nType: Recorded Course" +
               "\nVideo Count: " + videoCount + " videos" +
               "\n* Access anytime *";
    }
}

public class CoursePortal {
    public static void main(String[] args) {
        Course[] courses = {
            new LiveCourse("Java Programming", 40, "Dr. Smith", "Mon/Wed 2-4 PM"),
            new RecordedCourse("Web Development", 30, "Prof. Johnson", 25)
        };
        
        System.out.println("📚 Online Course Portal 📚\n");
        for (Course course : courses) {
            System.out.println(course.getCourseInfo());
            
        }
        
        System.out.println("Total Courses Available: " + Course.getTotalCourses());
    }
}