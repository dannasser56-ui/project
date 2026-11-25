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
}
