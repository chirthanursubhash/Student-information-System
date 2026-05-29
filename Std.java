package StudentMenu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;



public class studentmain {

	private static final String URL="jdbc:mysql://127.0.0.1:3306/db_25_02";
	private static final String user="root";
	private static final String pwd="062003";
	
	private static Connection getConnection() throws SQLException {
	    try {
	        // Load MySQL driver explicitly (Java 8+ compatible)
	        Class.forName("com.mysql.cj.jdbc.Driver");
	    } catch (ClassNotFoundException e) {
	        System.out.println("❌ MySQL JDBC Driver not found!");
	        System.out.println("Download: mysql-connector-java-8.0.33.jar");
	        throw new SQLException("Driver not found", e);
	    }
	    
	    // Updated URL for modern MySQL (useTimezone=true)
	    String updatedURL = "jdbc:mysql://127.0.0.1:3306/db_25_02?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
	    return DriverManager.getConnection(updatedURL, user, pwd);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice;
		
		
		while(true) {
			System.out.println("__Student Management System__");
			System.out.println("1.Add Student.");
			System.out.println("2.Update Student.");
			System.out.println("3.List All Student.");
			System.out.println("4.Delete Student Info");
			System.out.println("5.Exit.");
			System.out.println("Enter your choice : ");
			
			choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				addStudent();
				break;
			case 2:
				updateMenu();
				break;
			case 3:
				listAllStudents();
				break;
			case 4:
				deleteStudentInfo();
				break;
			case 5:
				System.out.println("Application is closing..." );
				sc.close();
				return;
			default:
				System.out.println("Invalid Option/Input  :  Choose Correctly... ");
			}
			
		}
		
	}
	
	
	
	private static void addStudent() {
		
		try(Connection conn=getConnection()){
			String sql="insert into students(sid,name,age,grade,email) values(?,?,?,?,?);";
			
			PreparedStatement ps=conn.prepareStatement(sql);
			Scanner scn=new Scanner(System.in);
			
			System.out.println("Enter Student Id : ");
			int id=scn.nextInt();
			scn.nextLine();
			
			System.out.println("Enter Student Name : ");
			String name=scn.nextLine();
			
			System.out.println("Enter Student Age : ");
			int age =scn.nextInt();
			scn.nextLine();
			
			System.out.println("Enter Student Grade : ");
			String grade=scn.nextLine();
			
			System.out.println("Enter Student Email : ");
			String email=scn.nextLine();
			scn.close();
			
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3, age);
			ps.setString(4, grade);
			ps.setString(5, email);
			
			int rows= ps.executeUpdate();
			
			System.out.println(rows>0? "Inserted Successfully":"Not Inserted");
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	private static void updateMenu() {
		System.out.println("\n--- Update Menu ---");
        System.out.println("1. Update Name");
        System.out.println("2. Update Age");
        System.out.println("3. Update Grade");
        System.out.println("4. Update Email");
        System.out.println("5. Back to Main Menu");
        System.out.print("Select Your Option: ");
        
        Scanner sc=new Scanner(System.in);
        sc.close();
        int option = sc.nextInt();
        
        switch (option) {
            case 1: 
            	updateStudentName();
            	break;
            case 2: 
            	updateStudentAge();
            	break;
            case 3: 
            	updateStudentGrade();
            	break;
            case 4: 
            	updateStudentEmail();
            	break;
            case 5: 
            	return;// Goes back to main while loop
            	
            default: 
            	System.out.println("Invalid input.");
            	
        }
        
	}
		
		private static void updateStudentName() {
			try(Connection conn=getConnection()){
				String sql="update students set name=? where sid=?";
				
				PreparedStatement ps=conn.prepareStatement(sql);
				Scanner Sc=new Scanner(System.in);
				
				System.out.println("Enter Student Id : ");
				int id=Sc.nextInt();
				Sc.nextLine();
				
				System.out.println("Enter Student Name : ");
				String name=Sc.nextLine();
				Sc.close();
				
				ps.setString(1, name);
				ps.setInt(2, id);
				
				int rows=ps.executeUpdate();
				System.out.println(rows>0? "Updatted Successfully":"Not Updatted");
				
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
		
		private static void updateStudentAge() {
			try(Connection conn=getConnection()){
				String sql="update students set Age=? where sid=?";
				
				PreparedStatement ps=conn.prepareStatement(sql);
				Scanner Sc=new Scanner(System.in);
				
				System.out.println("Enter Student Id : ");
				int id=Sc.nextInt();
				
				
				System.out.println("Enter Student Age : ");
				 int age=Sc.nextInt();
				Sc.close();
				ps.setInt(1, age);
				ps.setInt(2, id);
				
				int rows=ps.executeUpdate();
				System.out.println(rows>0? "Updateted Successfully":"Not Updatted");
				
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
		
		private static void updateStudentGrade() {
			try(Connection conn=getConnection()){
				String sql="update students set grade=? where sid=?";
				
				PreparedStatement ps=conn.prepareStatement(sql);
				Scanner Sc=new Scanner(System.in);
				
				System.out.println("Enter Student Id : ");
				int id=Sc.nextInt();
				Sc.nextLine();
				
				System.out.println("Enter Student Grade : ");
				String grade=Sc.nextLine();
				Sc.close();
				
				ps.setString(1, grade);
				ps.setInt(2, id);
				
				int rows=ps.executeUpdate();
				System.out.println(rows>0? "Updated Successfully":"Not Updated");
				
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
		
		private static void updateStudentEmail() {
			try(Connection conn=getConnection()){
				String sql="update students set email=? where sid=?";
				
				PreparedStatement ps=conn.prepareStatement(sql);
				Scanner Sc=new Scanner(System.in);
				
				System.out.println("Enter Student Id : ");
				int id=Sc.nextInt();
				Sc.nextLine();
				
				System.out.println("Enter Student Email : ");
				String email=Sc.nextLine();
				Sc.close();
				
				ps.setString(1, email);
				ps.setInt(2, id);
				
				int rows=ps.executeUpdate();
				System.out.println(rows>0? "Updated Successfully":"Not Updated");
				
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
		
		private static void listAllStudents() {
		
			try(Connection conn=getConnection()){
				String sql="select * from students";
				
				Statement st=conn.createStatement();
				
				ResultSet rs=st.executeQuery(sql);
				while(rs.next()) {
					System.out.println("------------------------------------");
					System.out.println("Id:"+rs.getInt("sid")+"|| Name:"+rs.getString("name")+"|| Age:"+rs.getInt("age")+"|| Grade:"+rs.getString("grade")+"|| Email:"+rs.getString("email"));
					System.out.println( );
					
				}
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
		private static void deleteStudentInfo() {
		
			try(Connection conn=getConnection()){
				String sql="delete from students where sid=?";
				
				PreparedStatement ps=conn.prepareStatement(sql);
				Scanner Sc=new Scanner(System.in);
				
				System.out.println("Enter Student Id : ");
				int id=Sc.nextInt();
				Sc.close();
				
				ps.setInt(1, id);
				
				int rows=ps.executeUpdate();
				System.out.println(rows>0? "Deleted Successfully":"Not Deleted");
				
				
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}


