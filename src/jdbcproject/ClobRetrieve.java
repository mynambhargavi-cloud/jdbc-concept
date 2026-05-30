package jdbcproject;
import java.sql.*;
import java.sql.Clob;
import java.io.*; 
public class ClobRetrieve {
	public static void main(String[] args) {  
		try{  
			Class.forName("com.mysql.cj.jdbc.Driver");  
			Connection con=DriverManager.getConnection(  
					"jdbc:mysql://localhost:3306/bhargavidb","root","Mbhargavi@1234");  

			PreparedStatement ps=con.prepareStatement("select * from clobtable");  
			ResultSet rs=ps.executeQuery();  
			if(rs.next()){ 

				Clob b=rs.getClob(2); 
				Reader r=b.getCharacterStream();
				
                String filepath="C:\\Users\\91709\\Downloads\\JDBC.txt";
				FileWriter fout=new FileWriter(filepath);  
				fout.write(filepath)  ;

				fout.close();  
			}  
			System.out.println("Clob Retrieving data");  

			con.close();  
		}catch (Exception e) 
		{e.printStackTrace();
		}  
	}  
}
