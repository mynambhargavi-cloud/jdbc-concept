package jdbcproject;
import java.sql.*;
public class JDBCUtility {

	static String url = "jdbc:mysql://localhost:3306/bhargavidb";
	static String uname = "root";
	static String pwd = "Mbhargavi@1234";
	
	
	public static Connection getConnection() 
	{
		Connection con  = null;
		try
	    {
		Class.forName("com.mysql.cj.jdbc.Driver");
        con  = DriverManager.getConnection(url,uname,pwd);		
		System.out.println(con);
	    }
	    catch(ClassNotFoundException e)
	    {
	    	e.printStackTrace();
	    }
	    catch(SQLException e)
	    {
	    	e.printStackTrace();
	    }
	    catch(Exception e)
	    {
	    	e.printStackTrace();
	    }
		
	    return con;  
	}
	
	public static void closeObjects(ResultSet rs,Statement stmt,Connection con)
	{
		try {
			if(rs != null) {
			 rs.close();
	     	}
			if(stmt != null) {
			 stmt.close();
			}
			if(con != null)
			{		
			 con.close();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
	
}
