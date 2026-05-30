package jdbcproject;
import java.sql.*;
import java.sql.Blob;
import java.io.*;  
public class BlobRetrieve {  
	public static void main(String[] args) {  
		try{  
			Class.forName("com.mysql.cj.jdbc.Driver");  
			Connection con=DriverManager.getConnection(  
					"jdbc:mysql://localhost:3306/bhargavidb","root","Mbhargavi@1234");  

			PreparedStatement ps=con.prepareStatement("select * from pictures");  
			ResultSet rs=ps.executeQuery();  
			if(rs.next()){ 

				Blob b=rs.getBlob(2); 
				byte barr[]=b.getBytes(1,(int)b.length()); 

				FileOutputStream fout=new FileOutputStream("C:\\Users\\91709\\Desktop\\baby.jpg");  
				fout.write(barr);  

				fout.close();  
			}  
			System.out.println("ok");  

			con.close();  
		}catch (Exception e) 
		{e.printStackTrace();
		}  
	}  
}  

