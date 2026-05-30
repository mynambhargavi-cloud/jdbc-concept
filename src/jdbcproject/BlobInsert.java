package jdbcproject;
import java.sql.*;
import java.io.*;
public  class BlobInsert {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub

		String sqlQuery = "insert into pictures (name,pic) values(?,?)";
       	Connection con = JDBCUtility.getConnection();
       	
       	if(con != null)
       		
       	{
 try {
				PreparedStatement pstmt = con.prepareStatement(sqlQuery);
				if(pstmt != null)
				{
					pstmt.setString(1,"Baby");
					File file = new File("C:\\Users\\91709\\Desktop\\baby.jpg");
					FileInputStream fis = new FileInputStream(file);
					pstmt.setBlob(2, fis);
					int rowsInserted =pstmt.executeUpdate();
					System.out.println(rowsInserted);
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
       	}
       	
		
		
		
		
	}

}
