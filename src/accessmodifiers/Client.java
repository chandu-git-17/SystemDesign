package accessmodifiers;

import java.util.Scanner;

public class Client {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Student student = new Student();
        student.name = sc.nextLine();
        student.gender = sc.nextLine();
        student.psp = sc.nextDouble();

    }

    public void display(Student st){


    }

}
