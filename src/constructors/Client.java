package constructors;

import java.util.ArrayList;

public class Client {
    public void display() {
        ArrayList<String> h = new ArrayList<String>();
        h.add("First");
        h.add("Second");
        Student s1 = new Student("chandu", "male", 22, h);

        Student s2 = new Student(s1); // copy constructor

        // Modify original
        s1.hobbies.add("Coding2");

        System.out.println("S1 hobbies: " + s1.hobbies);
        System.out.println("S2 hobbies: " + s2.hobbies); // reflects changes too
        System.out.println(s1.age +"  " + s1.hobbies);
    }

    public static void main(String[] args) {
        new Client().display();
    }
}
