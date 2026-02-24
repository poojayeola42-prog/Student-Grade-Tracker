import java.util.Scanner;

class Student
{
    int id;
    String name;
    int marks;

    void input(Scanner sc)
    {
        System.out.print("Enter Student ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks: ");
        marks = sc.nextInt();
    }

    void display()
    {
        System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks);
    }
}

public class StudentGradeTracker
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Student s[] = new Student[50];
        int count = 0;
        int choice, searchId;
        boolean found;

        while (true)
        {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            // ADD STUDENT
            if (choice == 1)
            {
                s[count] = new Student();
                s[count].input(sc);
                count++;
                System.out.println("Student Added Successfully!");
            }

            // VIEW STUDENTS
            else if (choice == 2)
            {
                if (count == 0)
                {
                    System.out.println("No Student Records Found!");
                }
                else
                {
                    for (int i = 0; i < count; i++)
                    {
                        s[i].display();
                    }
                }
            }

            // SEARCH STUDENT
            else if (choice == 3)
            {
                found = false;
                System.out.print("Enter Student ID to Search: ");
                searchId = sc.nextInt();

                for (int i = 0; i < count; i++)
                {
                    if (s[i].id == searchId)
                    {
                        s[i].display();
                        found = true;
                        break;
                    }
                }

                if (!found)
                    System.out.println("Student Not Found!");
            }

            // EXIT
            else if (choice == 4)
            {
                System.out.println("Program Closed!");
                break;
            }

            else
            {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}
