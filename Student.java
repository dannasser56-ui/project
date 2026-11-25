import java.util.ArrayList;

public class Student {
    String id;
    String name;
    ArrayList<Course> registeredCourses = new ArrayList<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addStudent(String id, String name) {
        if (findStudent(id) == null) {
            students.add(new Student(id, name));
            System.out.println("Student added ");
        } else {
            System.out.println("Student already exists");
        }

    }

    public void addStudent(String id, String name) {
        if (findStudent(id) == null) {
            students.add(new Student(id, name));
            System.out.println("Student added.");
        } else {
            System.out.println("Student already exists.");
        }
    }

    public void addCourse(String id, String name) {
        if (findCourse(id) == null) {
            courses.add(new Course(id, name));
            System.out.println("Course added.");
        } else {
            System.out.println("Course already exists.");
        }
        public void displayCourses(){
            for(Course c : courses){
                System.out.println( c.id +"  - "+c.name);
            }
        }
    }
}
