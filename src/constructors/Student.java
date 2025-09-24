package constructors;
import java.util.ArrayList;
import java.util.List;

public class Student {
    public String name;
    public String gender;
    public int age;
    public List<String> hobbies;

    public Student(String name, String gender, int age, ArrayList<String>  hobbies) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hobbies = hobbies;
    }

    public Student(Student student2) {
        this.name = student2.name;
        this.gender = student2.gender;
        this.age = student2.age;
        this.hobbies = student2.hobbies; // <-- SHALLOW COPY (just reference copy)
    }
}
