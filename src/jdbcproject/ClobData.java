package jdbcproject;
import java.io.*;  
import java.sql.*;  
  
public class ClobData {  
public static void main(String[] args) {  
try{  
Class.forName("com.mysql.cj.jdbc.Driver");  
Connection con=DriverManager.getConnection(  
		"jdbc:mysql://localhost:3306/bhargavidb","root","Mbhargavi@1234");  
              
PreparedStatement ps=con.prepareStatement(  
"insert into clobtable values(?,?)");  
              
File f=new File("C:\\Users\\91709\\Downloads\\JDBC.txt");  
FileReader fr=new FileReader(f);  
              
ps.setInt(1,101);  
ps.setCharacterStream(2,fr,(int)f.length());  
int i=ps.executeUpdate();  
System.out.println(i+" records affected");  
              
con.close();  
              
}catch (Exception e) {
e.printStackTrace();
}  
}  
}  
