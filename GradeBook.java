/* Intro to Data Structures : Program #1
A program to show the use of a list ADT using an array.
*/

import java.util.Scanner;
// Student ID is just an extra gimick to keep track of students

class Student {
    private String name; 
    private int ID;
    private double[] grades = new double[20];

    public void AddStudent(String name, int ID) {
        this.name = name;
        this.ID = ID;
        // Create Empty Grade Spaces in Student's Gradebook (Empty = -1)
        for (int i = 0; i < grades.length; i++) {
            grades[i] = -1;
        }
    }

    public void RemoveStudent() {
        this.name = null;
        this.ID = -1;
        for (int i = 0; i < grades.length; i++) {
            grades[i] = -1;
        }
    }

    public boolean AddGrade(double grade) {
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] == -1) {
                grades[i] = grade;
                return(true);
            }
        }
        return(false); // Unable to add the Grade
    }

    public boolean DeleteGradeAt(int index) {
        if (grades[index] != -1) {
            grades[index] = -1;
            return(true);
        }
        return(false); // No Grade Existed at the Index
    }
    
    public void RemoveAllGradesOf() {
        for (int i = 0; i < grades.length; i++) {
            grades[i] = -1;
        }
    }

    public boolean OverwriteStudent(String name) {
        RemoveAllGradesOf();
        this.name = name;
        return true;
    }

    public void PrintStudent() {
        System.out.println("Name: " + this.name);
        System.out.println("ID: " + this.ID);
        System.out.print("Grades: ");
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] != -1) {
                System.out.print(grades[i] + ", ");
            }
        }
        System.out.println("\n");
    }

    public double ScoreOf() {
        double sum = 0;
        int divideBy = 0;
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] != -1) {
                sum += grades[i];
                divideBy++;
            }
        }
        return (double)(sum/divideBy);
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }

    public double[] getGrades() {
        return grades;
    }
}

public class GradeBook {
    public static void main(String[] args) {
        // Create a Student Database that holds 20 Student Objects
        Student[] studentDatabase = new Student[20];

        boolean mainLoop = true;
        Scanner input = new Scanner(System.in);

        // Main Menu
        while(mainLoop) {
            System.out.println("-- Student Records Main Menu -- \n");
            System.out.print("1) Add a New Student \n");
            System.out.print("2) Remove a Student \n");
            System.out.print("3) Add a Student's Grade \n");
            System.out.print("4) Delete a Student's Grade \n");
            System.out.print("5) Sort Students by Name \n");
            System.out.print("6) Remove All Students \n");
            System.out.print("7) Remove All Grades from a Student \n");
            System.out.print("8) Overwrite a Student \n");
            System.out.print("9) Print a Student and their Grades \n");
            System.out.print("10) Print all Students \n");
            System.out.print("11) Print a Student's Average Grade \n");
            System.out.print("12) Print the Class Average \n");
            System.out.print("13) Exit \n");
            System.out.print("\nEnter Your Menu Choice: ");

            int choice = input.nextInt();
        switch(choice) {

        // Add a New Student
        case 1:
            // Find the next open slot in the Student Database
            int studentID = 0;
            while (studentID < studentDatabase.length && studentDatabase[studentID] != null) {
                studentID++;
            }
            // Database is Filled
            if (studentID == studentDatabase.length) {
                System.out.println("\nMaximum number of Students have been added to the database.\n");
                break;
            }

            // Create a new Student Object with the ID Number
            studentDatabase[studentID] = new Student();
            
            // User Inputs the Student's name
            System.out.print("\nEnter the Student's Name: ");
            input.nextLine();  // Catch unwanted character(s)
            
            // Create the New Student Object and Print Success Message
            studentDatabase[studentID].AddStudent(input.nextLine(), studentID);
            System.out.println("\n" + studentDatabase[studentID].getName() + " was successfully added.");
            System.out.println("Student ID: " + studentDatabase[studentID].getID() + "\n");
            break;
                

        // Remove a Student
        case 2:
            // Create Necessary Variables
            int removeID = -1;
            boolean removedStudent = false;
            boolean removedByName = false;
            boolean removedByID = false;

            // User Inputs the Student's Name or ID
            System.out.print("\nEnter the Student's Name or ID: ");
            input.nextLine();  // Catch unwanted character(s)
            String removeName = input.nextLine();

            // Check to see if the input is an ID and not a Name
            if (removeName.chars().allMatch(Character::isDigit)) {
                removeID = Integer.parseInt(removeName);}
        
            // Loop through the Students in the Database until the Correct one is Found
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null && (studentDatabase[i].getName()).toLowerCase().equals(removeName.toLowerCase())) {
                    studentDatabase[i].RemoveStudent();
                    studentDatabase[i] = null;
                    removedStudent = true;
                    removedByName = true;
                    break;
                }
                if (studentDatabase[i] != null && studentDatabase[i].getID() == removeID) {
                    studentDatabase[i].RemoveStudent();
                    studentDatabase[i] = null;
                    removedStudent = true;
                    removedByID = true;
                    break;
                }
            }
            
            // Print out Success Message if Student was Found and Removed
            if (removedStudent) {
                if (removedByName) {
                    System.out.println("\n" + removeName + " was removed.\n"); }
                if (removedByID) {
                    System.out.println("\nStudent with ID number " + removeID + " was removed.\n"); }
            }
            // Print out Failure Message if Student was not Found
            else {
                System.out.println("\nNo Student with that Name or ID exists.\n"); }
            break;


        // Add a Grade to a Student
        case 3: 
            // Create Necessary Variables
            int findStudentID = -1;
            int correctStudentID = -1;
            boolean gradeSent = false;
            boolean gradeAdded = false;

            // User Inputs the Student's Name or ID
            System.out.print("\nEnter the Student's Name or ID you want to add the Grade to: ");
            input.nextLine();  // Catch unwanted character(s)
            String findStudent = input.nextLine();

            // Check to see if the input is an ID and not a Name
            if (findStudent.chars().allMatch(Character::isDigit)) {
                findStudentID = Integer.parseInt(findStudent); }

            // User Inputs the Student's Grade
            System.out.print("\nEnter the Student's Grade Percentage: ");
            double studentGrade = input.nextDouble();

            // Loop through the Students that are defined and add the Grade to the Correct one
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null && (studentDatabase[i].getName()).toLowerCase().equals(findStudent.toLowerCase())) {
                    gradeAdded = studentDatabase[i].AddGrade(studentGrade);
                    gradeSent = true;
                    correctStudentID = i;
                    break;
                }
                if (studentDatabase[i] != null && studentDatabase[i].getID() == findStudentID) {
                    gradeAdded = studentDatabase[i].AddGrade(studentGrade);
                    gradeSent = true;
                    correctStudentID = i;
                    break;
                }
            }

            // Print out Success Message if Grade was added to Student
            if (gradeSent) {
                if (gradeAdded) {
                    System.out.println("\nThe Grade " + studentGrade + "% was added to " + studentDatabase[correctStudentID].getName() + ".\n"); }
                else {
                    System.out.println("\nThe Maximum Amount of Grades has already been added to this Student.\n"); }
            }
            // Print out Failure Message if Student was not Found
            else {
                System.out.println("\nNo Student with that Name or ID exists.\n"); }
            break;
            

        // Delete a Student's Grade
        case 4: 
            // Create Necessary Variables
            int findStudentID_C4 = -1;
            int correctStudentID_C4 = -1;
            boolean gradeSent_C4 = false;
            boolean gradeDeleted = false;

            // User Inputs the Student's Name or ID
            System.out.print("\nEnter the Student's Name or ID you want to Delete the Grade from: "); 
            input.nextLine();  // Catch unwanted character(s)
            String findStudentCase4 = input.nextLine();

            // Check to see if the input is an ID and not a Name
            if (findStudentCase4.chars().allMatch( Character::isDigit)) {
                findStudentID_C4 = Integer.parseInt(findStudentCase4); }

            // User Inputs the Student's Grade
            System.out.print("\nEnter the Index of the Grade you want to Delete: ");
            int studentGradeIndex = input.nextInt();

            // Loop through the Students that are defined and add the Grade to the Correct one
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null && (studentDatabase[i].getName()).toLowerCase().equals(findStudentCase4.toLowerCase())) {
                    gradeDeleted = studentDatabase[i].DeleteGradeAt(studentGradeIndex);
                    gradeSent_C4 = true;
                    correctStudentID_C4 = i;
                    break;
                }
                if (studentDatabase[i] != null && studentDatabase[i].getID() == findStudentID_C4) {
                    gradeDeleted = studentDatabase[i].DeleteGradeAt(studentGradeIndex);
                    gradeSent_C4 = true;
                    correctStudentID_C4 = i;
                    break;
                }
            }

            // Print out Success Message if Grade was added to Student
            if (gradeSent_C4) {
                if (gradeDeleted) {
                    System.out.println("\nThe Grade at Index " + studentGradeIndex + " was removed from " + studentDatabase[correctStudentID_C4].getName() + ".\n"); }
                else {
                    System.out.println("\nThere is No Grade at that Index.\n"); }
            }
            // Print out Failure Message if Student was not Found
            else {
                System.out.println("\nNo Student with that Name or ID exists.\n"); }
            break;
        
        
        // Sort Students by Name
        case 5:
            // Shift all Students to the Left, No Spaces in Indexes
            int openSpace = 0;
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null) {
                    studentDatabase[openSpace] = studentDatabase[i];
                    openSpace++;
                }
            }
            
            // Calculate current number of Students
            int maxLength = 0;
            while (studentDatabase[maxLength] != null) {
                maxLength++;
            }
            
            // Bubble Sort 
            Student temp;
            for (int i = 0; i < maxLength - 1; i++) {
                for (int j = 0; j < maxLength - 1 - i; j++) {
                    if ((studentDatabase[j].getName().toLowerCase()).compareTo(studentDatabase[j+1].getName().toLowerCase()) > 0) {
                        temp = studentDatabase[j];
                        studentDatabase[j] = studentDatabase[j+1];
                        studentDatabase[j+1] = temp;
                    }
                }
            }
            System.out.println("\nSorted Students by Name.\n"); 
            break;
            

        // Remove All Students
        case 6:
            // Loop through the Students in the Database, Removing each one
            for (int i = 0; i < studentDatabase.length; i++) {
                if ((studentDatabase[i] != null)) {
                    studentDatabase[i].RemoveStudent();
                    studentDatabase[i] = null;
                }
            }
            
            // Print Success Message if Database is now Empty
            int counter = 0;
            for (int i = 0; i < studentDatabase.length; i++) {
                if ((studentDatabase[i] == null)) {
                    counter++; 
                }
            }
            if (counter == studentDatabase.length) {
                System.out.println("\nAll Students were Removed. \n"); }

            // Print out Failure Message if All Student were not Removed
            else {
                System.out.println("\nUnsuccessful in Removing All Students.\n"); }
            break;


        // Delete All Grades from a Student (by name)
        case 7:
            // User Inputs the Student's Name or ID
            System.out.print("\nEnter the Student's Name you want to Remove the Grades from: ");
            input.nextLine();  // Catch unwanted character(s)
            String studentProfile = input.nextLine();

            // Loop through Students that are defined and Remove all Grades from the Correct one
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null && (studentDatabase[i].getName()).toLowerCase().equals(studentProfile.toLowerCase())) {
                    studentDatabase[i].RemoveAllGradesOf();
                }
            }

            // Print out Success Message
            System.out.println("\n" + studentProfile + "'s Grades were Removed.\n");
            break;


        // Overwrite a Student (by name)
        case 8:
            // Make sure Database is not Empty
            int stuCounter = 0;
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null) {
                    stuCounter++;
                }
            }
            if (stuCounter == 0) {
                System.out.println("Cannot overwrite Student if no Students exist.\n");
                break; }

            // User Inputs the Student's Name to Overwrite
            System.out.print("\nEnter the Student's Name you want to Overwrite: ");
            input.nextLine();  // Catch unwanted character(s)
            String overwriteStudent = input.nextLine();
            System.out.print("\nEnter the New Student's Name: ");

            // Loop through Students that are defined and Remove all Grades from the Correct one
            boolean overwritten = false;
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null && (studentDatabase[i].getName()).toLowerCase().equals(overwriteStudent.toLowerCase())) {
                    overwritten = studentDatabase[i].OverwriteStudent(input.nextLine());
                }
            }

            // Print out Success or Failure Message
            if (overwritten) {
                System.out.println("\n" + overwriteStudent + " was Overwritten.\n"); }
            else {
                System.out.println("\nUnsuccessful in Overwriting the Student.\n"); }
            break;


        // Print a Student and their Grades (by name)
        case 9:
            // User Inputs the Student's Name to Overwrite
            System.out.print("\nEnter the Student's Name: ");
            input.nextLine();  // Catch unwanted character(s)
            String printStudentProfile = input.nextLine();
            System.out.print("\n");

            // Loop through Students that are defined and Remove all Grades from the Correct one
            int wrongCounter = 0;
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null && (studentDatabase[i].getName()).toLowerCase().equals(printStudentProfile.toLowerCase())) {
                    studentDatabase[i].PrintStudent();
                }
                else {
                    wrongCounter++;
                }
            }

            // No Student Name matches the Input
            if (wrongCounter == studentDatabase.length) {
                System.out.println("No Student with that Name exists.\n"); }
            break;


        // Print all Students 
        case 10:
            System.out.print("\n");
            int emptyCounter = 0;
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null) {
                    studentDatabase[i].PrintStudent();
                }
                else {
                    emptyCounter++;
                }
            }

            // No Students in the Database
            if (emptyCounter == studentDatabase.length){
                System.out.println("There are Currently no Students in the Database.\n");
            }
            break;


        // Print a Student's Average Grade
        case 11:
            // Create Necessary Variables
            int findStudentID_C11 = -1;
            double average = 0;

            // User Inputs the Student's Name or ID
            System.out.print("\nEnter the Student's Name or ID: ");
            input.nextLine();  // Catch unwanted character(s)
            String findStudent_C11 = input.nextLine();

            // Check to see if the input is an ID and not a Name
            if (findStudent_C11.chars().allMatch(Character::isDigit)) {
                findStudentID_C11 = Integer.parseInt(findStudent_C11); }
            
            // Loop through the Students that are Defined and find the Correct one
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null && (studentDatabase[i].getName()).toLowerCase().equals(findStudent_C11.toLowerCase())) {
                    average = studentDatabase[i].ScoreOf();
                    break;
                }
                if (studentDatabase[i] != null && studentDatabase[i].getID() == findStudentID_C11) {
                    average = studentDatabase[i].ScoreOf();
                    break;
                }
            }
            System.out.println("\nAverage Percentage: " + average + "%\n");
            break;


        // Print the Class Average
        case 12:
            // Create Necessary Variables
            double sum = 0;
            int divideBy = 0;
            
            // Loop through the Students that are Defined, adding Grades
            for (int i = 0; i < studentDatabase.length; i++) {
                if (studentDatabase[i] != null) {
                    sum += studentDatabase[i].ScoreOf();
                    divideBy++;
                }
            }
            System.out.println("\nClass Average: " + (double)(sum/divideBy) + "%\n");
            break;


        // Close the Program
        case 13: 
            System.out.println("Closing Program...\n");
            input.close();
            System.exit(0);
        
        default: System.out.println("\nInvalid Menu Option!\n");
        }
    }
}
}