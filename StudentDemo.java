import java.util.Scanner;
class Student{
  int id; 
String name;
  Student(int id,String name)
  {
    this.id=id;
    this.name=name;
  }
  void display()
  {
    System.out.println("ID "+this.id);
    System.out.println("Name "+this.name);
  }
}
public class StudentDemo{
  public static void main(String[] args)
  {
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter student Id ");
    int id=sc.nextInt();
    sc.nextLine();//consume newLine
    System.out.print("Enter student Name ");
    String Name= sc.nextLine();
    Student s1= new Student( id,name);
    s1.display();
    sc.close();
  }
}
