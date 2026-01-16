//package Connection;
//import java.sql.*;
//
//public class JDBCCon {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		/*
//		 import packages
//		 load and register
//		 create connection
//		 create statement
//		 execute statement
//		 process and results
//		 close
//		 */
////		Jdbc:postgresql://host:port/database
//		
//	        String url = "jdbc:postgresql://localhost:5432/Demo";
//	        String user = "postgres";
//	        String password = "000";
//
//	        try {
//	            // Load PostgreSQL Driver (optional for newer JDBC versions)
//	            Class.forName("org.postgresql.Driver");
//	            
//
//	            // Establish Connection
//	            Connection con = DriverManager.getConnection(url, user, password);
//	            System.out.println("✅ Connected to PostgreSQL!");
//	            con.setSchema("public");
//	            
//	           
//	            // Create Statement
//	            Statement stmt = con.createStatement();
//
//	            // Execute Query
//	            ResultSet rs = stmt.executeQuery("SELECT * from public.\"Student\"");
//
//	            while (rs.next()) {
//	                System.out.println("PostgreSQL Version: " + rs.getInt("SID")+" "+rs.getString("sname"));
//	            }
//	            
//	            }
//	        catch(Exception e)
//	        {
//	        	System.out.println("Exception "+e);
//	        }
//
//}
//	        
//}
//	        
//	        


package Connection;
import java.sql.*;

public class JDBCCon
{
	public static void main(String args[])
	{
		/*follow below steps to do the JDBC
		 * import the packages
		 * load the driver
		 * Register the driver
		 * create connection
		 * create statement
		 * Execute statement
		 * close
		 */
		
		String url="jdbc:postgresql://localhost:5432/Demo?currentSchema=public";
		String user="postgres";
		String pass="000";
		String sql=("insert into \"Student\" values("+21","+sowmya","+95);
		
		try {
			//Load Driver
			//Class.forName("org.postgresql.Driver");  --optional
			
			//Create connection
			Connection Con=DriverManager.getConnection(url,user,pass);
//			Con.setSchema("public");
			
			System.out.println("Connection established");
			
			Statement st=Con.createStatement();
			ResultSet rs=st.executeQuery("Select sname from \"Student\" where \"SID\"=14");
			while(rs.next())
			{
				System.out.println("Output data of the query is: "+rs.getString("sname"));
			}
			Con.close();
			System.out.println("Connection closed");
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Exception"+e);
		}
		
		
	}
}


