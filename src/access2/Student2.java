package access2;

import accessmodifiers.Student;

public class Student2 extends Student {


    public void display(){
        System.out.println(name);
        System.out.println(gender);

    }
    public static void main(String[] args){
        Student2 s = new Student2();
        System.out.println(s.gender);
    }
}
