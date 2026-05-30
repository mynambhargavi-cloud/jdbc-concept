package jdbcproject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
class thirdpgm {
    
public static void main (String[] args) {
	   String DB_URL = "jdbc:mysql://localhost:3306/bhargavidb";
	    String USER = "root";
	   String PASS = "Mbhargavi@1234";

      // Open a connection
	  
      try(Connection con = DriverManager.getConnection(DB_URL, USER, PASS);
         Statement stmt = con.createStatement();
      ) {
    	  
         // Execute a query
//         System.out.println("Inserting records into the table...");          
//         String sql = "INSERT INTO student VALUES (11, 'Bhanu',79)";
//         stmt.executeUpdate(sql);
//         sql = "INSERT INTO student VALUES (12, 'Mahnaz', 75)";
//         stmt.executeUpdate(sql);
//         sql = "INSERT INTO student VALUES (13, 'Zaid',80)";
//         stmt.executeUpdate(sql);
//         sql = "INSERT INTO student VALUES(14, 'Sumit',48)";
//         stmt.executeUpdate(sql);
        // System.out.println("Inserted records into the table...");  
         String sql = "DELETE FROM student " +
                 "WHERE stud_id = 10";
              stmt.executeUpdate(sql);
              String sqlQuery="select * from student";
              ResultSet rs = stmt.executeQuery(sqlQuery);
              System.out.println("sid \t sname \t   marks");
  		    while(rs.next())
  		    {
  		    	int sid = rs.getInt(1);
  		    	String sname = rs.getString(2);
  		    	int marks = rs.getInt(3);
  		    	
  		    	System.out.println(sid+"\t "+sname+"\t "+marks);	
  		    	
  		    }
  		    
  		    rs.close();
       
      } catch (SQLException e) {
         e.printStackTrace();
      } 
   }
}




	
