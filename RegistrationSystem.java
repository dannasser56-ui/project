import java.util.ArrayList;
public class RegistrationSystem {
    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Course> courses = new ArrayList<>();
    public Student findStudent(String id ){
        for (Student s:students ){
            if (s.id.equals(id)){
                return s;
            }
        }
        return null;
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
        public void registerStudent(String studentId, String courseId) {
            Student s = findStudent(studentId);
            Course c = findCourse(courseId);

            if (s == null || c == null) {
                
                System.out.println("Student registered for the course.");
            } else  if (s.registeredCourses.contains(c)){
                System.out.println("Student already registered for the course.");
            } else {
                s.registeredCourses.add(c);
                System.out.println("Student registered for the course.");
            }
        }}
        public void displayRegisteredCourses(String id){
            Student s = findStudent(id);
            if(s==null){
                System.out.println ("student not found ");
            }else {
                for(Course c : s.registeredCourses){
                    System.out.println(c.id+ " - " +c.name);
                }
            }
        }
}
