package inheritance;

public class User {

    public  String name;
    public String gender;
    public int age;


    public static void main(String[] args) {
        Client client =  new Client();
        client.display();
    }
}
