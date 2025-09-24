package access2;

import accessmodifiers.Student;

import java.util.Scanner;

public class Client2 extends Student{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Client2 c = new Client2();
        System.out.println(c.name);


    }
    public void display(){
        System.out.println(name);
    }

}
