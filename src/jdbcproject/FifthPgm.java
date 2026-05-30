package jdbcproject;
import java.sql.*;
import java.util.Scanner;
import com.mysql.cj.jdbc.Driver;
public class FifthPgm {

	public static void main(String[] args) throws SQLException{
		// TODO Auto-generated method stub
     Driver driver=new Driver();
     DriverManager.registerDriver(driver);
     String url = "jdbc:mysql://localhost:3306/bhargavidb";
		String uname = "root";
		String pwd = "Mbhargavi@1234";
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the student id");
		int stud_id=sc.nextInt();
		System.out.println("Enter the student name");
		String stud_name=sc.next();
		stud_name="'"+stud_name+"'";
		System.out.println("Enter the student marks");
		int marks=sc.nextInt();
		
		Connection con = DriverManager.getConnection(url,uname,pwd);
		Statement stmt=con.createStatement();
		 String formattedInsertQuery = String.format("insert into Student(stud_id,stud_name,marks) values(%d,%s,%d)",stud_id,stud_name,marks);
		 stmt.executeUpdate(formattedInsertQuery);
		 ResultSet rs =stmt.executeQuery("select * from student");
		 System.out.println("sid \t sname \t   marks");
		    while(rs.next())
		    {
		    	int sid = rs.getInt(1);
		    	String sname = rs.getString(2);
		    	int mark = rs.getInt(3);
		    	
		    	System.out.println(sid+"\t "+sname+"\t "+mark);	
		    	
		    }
		    
		    rs.close();
		    
		    stmt.close();
		    con.close();

		
     
	}

}
