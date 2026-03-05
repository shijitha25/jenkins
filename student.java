import java.util.Scanner;
public class student {
    String name;
    int age;
    public student(String name,int age){
        this.name=name;
        this.age=age;
    }
    public void display(){
        System.out.println("Name"+":"+name);
        System.out.println("Age"+":"+age);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name:");
        String name= sc.nextLine();
        System.out.println("Enter the age:");
        int age = sc.nextInt();
        student s1 = new student(name,age);
       
        s1.display();
       sc.close();
    }
   
}
