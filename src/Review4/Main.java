package Review4;

import java.util.ArrayList;
import java.util.Scanner;

class Student{
    String name;
    int[] grades;
    Student(String name, int[] grades){
        this.name = name;
        this.grades = grades;
    }
    public double calculateAverage(){
        int sum = 0;
        for(int grade:grades){
            sum  += grade;
        }
        return (double)(sum / grades.length);
    }
    void displayInfo(){
        System.out.print("Name: " + name + "| Grades: ");
        for(int grade:grades){
            System.out.print(grade + " ");
        }
        System.out.println("| Average: " + calculateAverage());
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        while(true){
            System.out.print("Enter your name (or 'stop'): ");
            String name = scanner.nextLine();
            if(name.equalsIgnoreCase("stop")){
                break;
            }
            int[] grades = new int[5];
            for(int i = 0; i < grades.length; i++){
                System.out.println("Enter grade " + (i+1) + ": ");
                grades[i] = scanner.nextInt();
            }
            scanner.nextLine();
            students.add(new Student(name, grades));
        }
        System.out.println("\n --- Student list --- ");
        for(Student st:students){
            st.displayInfo();
        }
        scanner.close();
    }
}
