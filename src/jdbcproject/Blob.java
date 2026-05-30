package jdbcproject;
import java.sql.*;  
import java.io.*;  
public class Blob {  
	public static void main(String[] args) {  
		try{  
			Class.forName("com.mysql.cj.jdbc.Driver");  
			Connection con=DriverManager.getConnection(  
					"jdbc:mysql://localhost:3306/bhargavidb","root","Mbhargavi@1234");  
			PreparedStatement ps=con.prepareStatement("insert into pictures values(?,?)");  
			ps.setString(1,"Nature");  
			FileInputStream fin=new FileInputStream("C:\\Users\\91709\\Desktop\\nature.jpg");  
			ps.setBinaryStream(2,fin,fin.available());  
			int i=ps.executeUpdate();  
			System.out.println(i+" records affected");  
			con.close();  
		}
		catch (Exception e) {
			e.printStackTrace();
		}  
	}  
}  
