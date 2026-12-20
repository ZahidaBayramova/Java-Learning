
import java.util.function.Predicate;
import java.util.ArrayList;
public class StudentService{
    ArrayList<Student> students=new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);


    }
    public void displayStudents(){
        students.forEach(student->System.out.println(student));
    }
    public void displaySuccesfulStudents() {
    Predicate<Student> successful = student -> student.getGrade() > 50;

    students.forEach(student -> {
        if (successful.test(student)) {
            System.out.println(student);
        }
    });
}
}