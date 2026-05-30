package jdbcproject;
import java.sql.*;  
class MetaData{  
	public static void main(String args[]){  
		try{  
			Class.forName("com.mysql.cj.jdbc.Driver");  
			Connection con=DriverManager.getConnection(  
					"jdbc:mysql://localhost:3306/bhargavidb","root","Mbhargavi@1234");  

			PreparedStatement ps=con.prepareStatement("select * from student");  
			ResultSet rs=ps.executeQuery();  
			ResultSetMetaData rsmd=rs.getMetaData();  
        System.out.println("Total columns: "+rsmd.getColumnCount());  
		System.out.println("Column Name of 1st column: "+rsmd.getColumnName(1));  
		System.out.println("Column Type Name of 1st column: "+rsmd.getColumnTypeName(1));  
		System.out.println("Column Name of 2nd column: "+rsmd.getColumnName(2));  
		System.out.println("Column Type Name of 2nd column: "+rsmd.getColumnTypeName(2));
		System.out.println("Column Name of 3rd column: "+rsmd.getColumnName(3));  
		System.out.println("Column Type Name of 3rd column: "+rsmd.getColumnTypeName(3));  


			con.close();  
		}catch(Exception e){ System.out.println(e);
		}  
	}  
}  


