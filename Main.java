import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("John Doe", 10, 12345);
        try (ObjectOutputStream out =
         new ObjectOutputStream(new FileOutputStream("student.dat"))) {
    out.writeObject(student);
} catch (IOException e) {
    System.out.println("לא הצלחנו לשמור את הקובץ.");
}
        try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream("student.dat"))) {
            Student loadedStudent = (Student) in.readObject();
            System.out.println("Name: " + loadedStudent.name);
System.out.println("Class number: " + loadedStudent.classNumber);
System.out.println("ID: " + loadedStudent.id);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("לא הצלחנו לקרוא את הקובץ.");
        }
    }
}
