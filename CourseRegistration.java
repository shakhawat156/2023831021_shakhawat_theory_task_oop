class Student {
    int id;
  String name;
    String program;
    void displayStudent() {
      System.out.println("student name: " + name);
        System.out.println("student id: " + id);
      System.out.println("program: " + program);
    }
}
class Instructor {
    int id;
  String name;
    String department;
  String title;
    void displayInstructor() {
      System.out.println("instructor: " + name);
        System.out.println("department: " + department);
    }
}
class Course {
    int id;
  String syllabus;
    String title;
  int credits;
    String prerequisite;
    void displayCourse() {
      System.out.println("course: " + title);
        System.out.println("credits: " + credits);
    }
}
class CourseOffering {
    int studentId;
  int instructorId;
    int courseId;
  String time;
    int sectionNo;
  int roomId;
    int year;
  String semester;
    void registerCourse() {
      System.out.println("course registered");
    }
  void displayDetails() {
        System.out.println("course id: " + courseId);
      System.out.println("section: " + sectionNo);
        System.out.println("semester: " + semester);
  }
}
public class CourseRegistration {
    public static void main(String[] args) {
      Student s = new Student();
        Instructor i = new Instructor();
      Course c = new Course();
        CourseOffering co = new CourseOffering();
      s.id = 101;
        s.name = "rahim";
      s.program = "swe";
        i.id = 201;
      i.name = "karim";
        i.department = "cse";
      c.id = 301;
        c.title = "java programming";
      c.credits = 3;
        co.studentId = s.id;
      co.instructorId = i.id;
        co.courseId = c.id;
      co.sectionNo = 1;
        co.semester = "1-1";
      s.displayStudent();
        i.displayInstructor();
      c.displayCourse();
        co.registerCourse();
      co.displayDetails();
    }
}