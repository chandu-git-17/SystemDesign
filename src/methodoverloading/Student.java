package methodoverloading;

import java.util.Scanner;

public class Student {
    String name;
    int age;

    void printHello(){
        System.out.println("Hello");
    }
    void printHello(String name){
        System.out.println("Hello "+name);
    }
    //the above two methods works perfectly

//    String printHello(String name){
//        System.out.println("Hello "+name);
//    }
    //this will not work because the method signature is same as the above method.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = sc.nextInt();
        Student student = new Student();
        student.printHello(name);
    }
}
