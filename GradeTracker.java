import java.util.Scanner;
public class GradeTracker
{
 public static void main(String [] args)
 {
  Scanner Sc=new Scanner(System.in);
  System.out.print("Enter the student name");
  String name=Sc.nextLine();
  System.out.print("Enter"+name+"'s grade;");
  int grade=Sc.nextInt();
  System.out.println("\n student added ");
  System.out.println("Student:"+name+"grade:"+grade);
  Sc.close();
 }
}
