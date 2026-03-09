import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Student details:");

        String name;
        System.out.println("Enter name:");
        name = sc.nextLine();
        System.out.println("Name: " + name);

        int age;
        System.out.println("Enter age:");
        age = sc.nextInt();
        System.out.println("Age: " + age);

        int phone;
        System.out.println("Enter mobile number:");
        phone=sc.nextInt();
        System.out.println("Number:"+phone);
    }
}