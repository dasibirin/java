import java.io.Serializable;

public class Student  implements Serializable {
   

    String name;
    int classNumber;
    int id;
    public Student(String name, int classNumber, int id) {
        this.name = name;
        this.classNumber = classNumber;
        this.id = id;
    }
 
}
