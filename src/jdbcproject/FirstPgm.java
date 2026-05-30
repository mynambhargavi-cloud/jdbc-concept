package jdbcproject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.mysql.cj.jdbc.Driver;
public class FirstPgm {

	public static void main(String[] args)throws SQLException {
		// TODO Auto-generated method stub
		Driver driver = new Driver();
		
	     DriverManager.registerDriver(driver);
	     String url = "jdbc:mysql://localhost:3306/bhargavidb";
			String uname = "root";
			String pwd = "Mbhargavi@1234";
			
			Connection con = DriverManager.getConnection(url,uname,pwd);
			Statement stmt = con.createStatement();
			String sqlSelectQuery = "select stud_id,marks,stud_name from student";
			
		    ResultSet rs =stmt.executeQuery(sqlSelectQuery);
		    System.out.println("sid \t sname \t   marks");
		    while(rs.next())
		    {
		    	int sid = rs.getInt(1);
		    	String sname = rs.getString(3);
		    	int marks = rs.getInt(2);
		    	
		    	System.out.println(sid+"\t "+sname+"\t "+marks);	
		    	
		    }
		    
		    rs.close();
		    
		    stmt.close();
		    con.close();
	}

}

