package studentManagementSystem;

import java.util.Scanner;

public class StudentManagementSystem 
	{
		public static void main(String args[]) 
		{
			Scanner sc=new Scanner(System.in);
			while(true)
			{
				System.out.println("\n");
				System.out.println("---Student management system---");
				System.out.println("   1. add student details ");
				System.out.println("   2. display student details ");
				System.out.println("   3. delete student details ");
				System.out.println("   4. update student details ");
				System.out.println("   5. exit ");
				System.out.println("   Enter which option i perform for you: ");
				int option=sc.nextInt();
				sc.nextLine();
				switch(option)
				{
				case 1:
					StudentService.addStudent(sc);
					break;
				case 2:
					StudentService.displayStudent(sc);
					break;
				case 3:
					StudentService.deleteStudent(sc);
					break;
				case 4:
					StudentService.updateStudent(sc);
					break;
				case 5:
					System.out.println("Goodbye!");
                    return;
                default:
                	     System.out.println("invalid option");
					
				}
				
				
			}
		}
	}
