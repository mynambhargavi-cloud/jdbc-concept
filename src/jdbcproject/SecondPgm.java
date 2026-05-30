package jdbcproject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
 class SecondPgm {
	public static void main(String[] args) {
		// TODO Auto-generated method stub


		String url = "jdbc:mysql://localhost:3306/bhargavidb";
		String uname = "root";
		String pwd = "Mbhargavi@1234";
		
		Connection con = null;
		Statement statement = null;
		ResultSet rs = null;
		
		try
		{
				 con = DriverManager.getConnection(url,uname,pwd);
				 if(con != null)	
			     {
				     statement = con.createStatement();
				     if(statement != null)
				     { 	
				    	 
				     rs = statement.executeQuery("select * from student");
			           if(rs != null)
			           {
			        	 System.out.println("sid \t sname \t marks");
					     while(rs.next())
					     {
					    	int sid = rs.getInt(1);
					    	String sname = rs.getString(2);
					    	int marks = rs.getInt(3);
					    	
					    	System.out.println(sid+"\t "+sname+"\t"+marks);	
					    	
					    }	
			         }
			     }
			}	 
		}
		 catch(SQLException se)
		{
			 se.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(rs != null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(statement != null)
			{
				try {
					statement.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(con != null)
			{
				try {
					con.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		}		
		
		
		
		
	}
}
