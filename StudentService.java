package studentManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class StudentService 
{
	 static void addStudent(Scanner sc)
	{
		try(Connection con=DBConnection.connection())
		{
			System.out.println("enter student name: ");
			String name=sc.nextLine();
			System.out.println("enter student id: ");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("enter department name : ");
			String dept=sc.nextLine();
			System.out.println("enter student age: ");
			int age=sc.nextInt();
			sc.nextLine();
			System.out.println("enter student email: ");
			String email=sc.nextLine();
			System.out.println("enter student phone number: ");
			String phNumber=sc.nextLine();
			PreparedStatement ps=con.prepareStatement
					("insert into students(name,id,department,age,email,phNumber) values (?,?,?,?,?,?)");
			ps.setString(1, name);
			ps.setInt(2, id);
			ps.setString(3, dept);
			ps.setInt(4, age);
			ps.setString(5, email);
			ps.setString(6, phNumber);
			int rows = ps.executeUpdate();  
	        System.out.println(rows > 0 ? "Student added successfully!" : "Insert failed.");
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
	public static void displayStudent(Scanner sc)
	{
		try(Connection con=DBConnection.connection())
		{
			Statement stmt=con.createStatement();
			System.out.println("enter 1 for all student details or 0 for particular student details: ");
			int number=sc.nextInt();
			if(number==1)
			{
				System.out.println("id   | name    | age | department|    email           |    ph number ");
				ResultSet rs=stmt.executeQuery("select * from students");
				while(rs.next())
				{
					System.out.println(rs.getInt("id")+"     "+rs.getString("name")+"   "+rs.getInt("age")+"        "
							+rs.getString("department") +"      "+rs.getString("email")+"      "+rs.getString("phNumber"));
				}
			}
			else
			{
				System.out.println("enter student id: ");
				int id=sc.nextInt();
				System.out.println("id   | name    | age | department|    email           |    ph number ");
				 PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE id=?");
	                ps.setInt(1, id);
	                ResultSet rs = ps.executeQuery();
	                if (!rs.next()) 
	                {
	                    System.out.println("No record found with id: " + id);
	                 } 
	                else
	                {
	                    do 
	                    {
	                    	System.out.println(rs.getInt("id")+"     "+rs.getString("name")+"   "+rs.getInt("age")+"        "
	    							+rs.getString("department") +"      "+rs.getString("email")+"      "+rs.getString("phNumber"));
	                    } while (rs.next());
		    }
			}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
	public static void updateStudent(Scanner sc)
	{
		try(Connection con=DBConnection.connection())
		{
			System.out.println("Enter student id which student details you want to update");
			int sid=sc.nextInt();
			sc.nextLine();
			 PreparedStatement check = con.prepareStatement(
			            "SELECT 1 FROM students WHERE id = ?"
			        );
			        check.setInt(1, sid);
			        ResultSet rs = check.executeQuery();

			        if (!rs.next()) {
			            System.out.println("No student record found with id " + sid);
			            return; // exit the method early
			        }
			System.out.print("New Name: ");
            String name = sc.nextLine();
            System.out.print("New Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("New Department: ");
            String dept = sc.nextLine();
            System.out.print("New Email: ");
            String email = sc.nextLine();
            System.out.print("New phone number: ");
            String phNumber = sc.nextLine();
			PreparedStatement ps=con.prepareStatement("update students set name=?,age=?,department=?,email=?,phNumber=? where id=?");
			ps.setString(1, name);
			ps.setInt(2,age);
			ps.setString(3,dept);
			ps.setString(4,email);
			ps.setString(5,phNumber);
			ps.setInt(6, sid);
			int rows=ps.executeUpdate();
			if(rows>0)
			{
				System.out.println("student details updated successfully");
			}
			else
			{
				System.out.println("no student record found with that id");
			}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
	public static void deleteStudent(Scanner sc)
	{
		try(Connection con=DBConnection.connection())
		{
			System.out.println("Enter id whic student details you want to delete: ");
			int Sid=sc.nextInt();
			PreparedStatement ps=con.prepareStatement("delete from students where id=?");
			ps.setInt(1, Sid);
			int rows=ps.executeUpdate();
			if(rows>0)
			{
				System.out.println("dleted successfully");
			}
			else
			{
				System.out.println("no record found with that id");
			}
		}
			catch(Exception e)
			{
				System.out.println(e.getMessage());
			}
	}
}

