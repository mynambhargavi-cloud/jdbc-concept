package jdbcproject;
import java.sql.*;

import com.mysql.cj.jdbc.Driver;
public class FourthPgm {

	public static void main(String[] args)throws SQLException {
		// TODO Auto-generated method stub
		Driver driver = new Driver();
		
	     DriverManager.registerDriver(driver);
	     String url = "jdbc:mysql://localhost:3306/bhargavidb";
			String uname = "root";
			String pwd = "Mbhargavi@1234";
			
			Connection con = DriverManager.getConnection(url,uname,pwd);
			PreparedStatement stmt = con.prepareStatement("select * from student");
			//String sqlSelectQuery = "select stud_id,marks,stud_name from student";
			String sqlInsertQuery = "insert into student(stud_id,stud_name,marks) values(16,'sravani',89)";
			  String sqlUpdateQuery = "update student set marks=80 where stud_name='sumit'";
			  String sqlDeleteQuery = "delete from student where stud_name='Zaid'";
			  stmt.executeUpdate(sqlInsertQuery);
			  stmt.executeUpdate(sqlUpdateQuery);
			  stmt.executeUpdate(sqlDeleteQuery);
		    ResultSet rs =stmt.executeQuery();
		    System.out.println("sid \t sname \t marks");
		    while(rs.next())
		    	
		    	
		    {
		    	int sid = rs.getInt(1);
		    	String sname = rs.getString(2);
		    	int marks = rs.getInt(3);
		    	
		    	System.out.println(sid+"\t"+sname+"\t"+marks);	
		    	
		    }
		    
		    rs.close();
		    
		    stmt.close();
		    con.close();
    	  }
       }
       
       