package inheritance;

public class Client extends User {
    public static void main(String[] args) {
        Client client = new Client();
        B a = new B();
        System.out.println(a);
//        System.out.println(client.age);
//        System.out.println(client.gender);
//        System.out.println(client.name);
    }
    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Age: " + age);
    }



}
