package Assignment_1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class SetAe {

	public static void main(String[] args) {
		Connection con=null;

		try {
		
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded sucessfully!!");
		con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
		System.out.println("connection created sucessfully!!");
		DatabaseMetaData dm=con.getMetaData();
		System.out.println("Driver name:"+dm.getDatabaseProductName());
		System.out.println("Driver name:"+dm.getDriverName());
		System.out.println("list of tables");
		ResultSet rs=dm.getTables(null,"public","%",new String[] {"TABLE"});
		while(rs.next()) {
			System.out.println(rs.getString("TABLE_NAME"));
		}
		}catch(Exception e) {
			System.out.println("error:"+e);
		}
	}

}
