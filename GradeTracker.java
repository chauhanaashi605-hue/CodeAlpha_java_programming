import java.util.Scanner;
import java.util.ArrayList;

public class GradeTracker
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> grades = new ArrayList<>();
        
        System.out.println(" Student Grade Tracker ");
        
        while(true)
        {
            System.out.print("Enter the student name (or type 'exit' to finish): ");
            String name = sc.nextLine();
            
            if(name.equalsIgnoreCase("exit")) {
                break;
            }
            
            System.out.print("Enter " + name + "'s grade: ");
            int grade = sc.nextInt();
            sc.nextLine(); // Clear the scanner buffer
            
            names.add(name);
            grades.add(grade);
            System.out.println("Student added successfully!\n");
        }
        
        if(names.isEmpty()) {
            System.out.println("No student data entered.");
        } else {
            int total = 0;
            int highest = grades.get(0);
            int lowest = grades.get(0);
            String highestStudent = names.get(0);
            String lowestStudent = names.get(0);
            
            for(int i = 0; i < grades.size(); i++) {
                int currentGrade = grades.get(i);
                total += currentGrade;
                
                if(currentGrade > highest) {
                    highest = currentGrade;
                    highestStudent = names.get(i);
                }
                if(currentGrade < lowest) {
                    lowest = currentGrade;
                    lowestStudent = names.get(i);
                }
            }
            
            double average = (double) total / grades.size();
            
            System.out.println("\n GRADE SUMMARY ");
            System.out.printf("Average Grade: %.2f\n", average);
            System.out.println("Highest Grade: " + highest + " (" + highestStudent + ")");
            System.out.println("Lowest Grade: " + lowest + " (" + lowestStudent + ")");
        }
        
        sc.close();
    }
}

