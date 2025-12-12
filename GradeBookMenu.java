package studentgradebook;

import java.util.InputMismatchException;
import java.util.Scanner;


public class GradeBookMenu 
{
    Scanner input = new Scanner(System.in);
    private String studentName,studentSurname;
    private int studentID;
    Student student;
    private int selection;
    
    public void DisplayMenu() 
    {
        String menuDescription = "\t" +
                "1 - Add Student\n\t" +
                "2 - Display All Students\n\t" +
                "3 - Add A Grade for a student using their ID\n\t" +
                "4 - Display a particular student using his/her ID\n\t" +
                "5 - Terminate\n" + "\t";

        boolean terminate = false;

        do{  
            try{
                System.out.print(menuDescription + "\nChoose option: ");
                selection = input.nextInt();

                switch (selection) 
                {
                    case 1:  addStudent();                       
                    break;

                    case 2:  displayAllStudents();                 
                    break;

                    case 3:  addGradeWithID();             
                    break;

                    case 4:  displayStudentWithID();                      
                    break;           

                    case 5:  terminate = true;                           
                    break;

                    default:       
                      throw  new InvalidMenuSelectionException("Wrong menu choice error");
                }
            }
            catch(InvalidMenuSelectionException ex)
            {
                System.err.println("Error wrong menu choice");
            }
            catch(InputMismatchException e)
            {
            System.err.println("Input Mismatch Exception Error");
            input.next();
            }

        } while (!terminate);
    }
    
    Student[] studentArray = new Student[3];
    public void addStudent() 
    {
        
        for (int i = 0; i < studentArray.length; i++) 
        {
            Scanner input = new Scanner(System.in);
            System.out.print("Student Name: ");
            studentName = input.nextLine();
            System.out.println("Student Surname: ");     
            studentSurname = input.nextLine();        
            student = new Student(studentName,studentSurname);
            studentArray[i]=student;
        }   
    }

    private void displayAllStudents() 
    {
        for(int i=0;i<studentArray.length;i++)
        {
            System.out.println(studentArray[i]);
        }
    }

    private void addGradeWithID() 
    {
        int grade=0;
        double percentage=0;
        try
        {
            Scanner input = new Scanner(System.in);

            System.out.println("Enter students ID: ");
            studentID = input.nextInt();


            System.out.println("Enter students grade: ");
            grade = input.nextInt();

            System.out.println("Enter percentage: ");
            percentage = input.nextDouble();
        }
        catch(InputMismatchException e){
            System.err.println("Input Mismatch Exception Error");
        }
        try {
            studentArray[studentID-1].addGrade(percentage, grade);
        } 
        catch (InvalidPercentageException e) {
            System.err.println("Wrong Percentage");
        }
        catch(IndexOutOfBoundsException e){
            System.err.println("Index out of bounds error");
        }
    }

    private void displayStudentWithID() 
    {
        try{
            Scanner input = new Scanner(System.in);
            System.out.println("Enter students ID that you want to display: ");
            int ID;
            ID = input.nextInt();
            System.out.println(studentArray[ID-1]);
        }
        catch(IndexOutOfBoundsException e){
            System.err.println("Index out of bounds error");
        }
        catch(InputMismatchException e){
            System.err.println("Input Mismatch Exception Error");
        }
    }
}