package jdbcproject;

import java.sql.*;
public class StoredProcedure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try{  
			Class.forName("com.mysql.cj.jdbc.Driver");  
			Connection con=DriverManager.getConnection(  
					"jdbc:mysql://localhost:3306/bhargavidb","root","Mbhargavi@1234");  

			CallableStatement ps=con.prepareCall("{call getEmployeeData2(?)}"); 
            ps.setInt(1, 5);
			ResultSet rs=ps.executeQuery();  
			while(rs.next()){ 
               int s1=rs.getInt(1);
               String s2=rs.getString(2);
               
				System.out.println(s1+" "+s2);
			}  
			 
			con.close();  
		}catch (Exception e) 
		{e.printStackTrace();
		}
	}

}
