package Assignment_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class SetCa {

	public static void main(String[] args) {
		Connection con=null;
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded sucessfully!!");
			con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
			System.out.println("connection created sucessfully!!");
			con.setAutoCommit(false);
			System.out.println("enter student roll no:");
			int rollno=sc.nextInt();
			System.out.println("enter student name:");
			String name=sc.next();
			System.out.println("enter student per:");
			Float per=sc.nextFloat();
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?)");
			ps.setInt(1, rollno);
			ps.setString(2, name);
			ps.setFloat(3, per);
            ps.executeUpdate();
            System.out.println("first record inserted ");
            System.out.println("enter student roll no:");
			int rollno1=sc.nextInt();
			System.out.println("enter student name:");
			String name1=sc.next();
			System.out.println("enter student per:");
			Float per1=sc.nextFloat();
			PreparedStatement ps1=con.prepareStatement("insert into student values(?,?,?)");
			ps1.setInt(1, rollno1);
			ps1.setString(2, name1);
			ps1.setFloat(3, per1);
            ps1.executeUpdate();
            System.out.println("second record inserted ");
			if (per1==98) {
				con.rollback();
	            System.out.println("second record codition matched");
	            System.out.println("rolled back");
			}else{
				con.commit();
	            System.out.println("commited");

			}
	}catch(Exception e)
		{
        System.out.println("error:"+e);
		}
sc.close();
}
}
