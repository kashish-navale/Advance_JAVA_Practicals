package Assignment_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class SetBd {

	public static void main(String[] args) {
		Connection con=null;
		Statement stmt=null;
		try {
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded sucessfully!!");
		con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
		System.out.println("connection crpublic class display extendseated sucessfully!!");
		stmt=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
		ResultSet rs=stmt.executeQuery("select * from student");
		Scanner sc=new Scanner(System.in);
		int ch;
			System.out.println("1.update");
			System.out.println("2.delete");
			System.out.println("3.exit");
			System.out.println("enter your choice:");
			ch=sc.nextInt();
			System.out.println("enter rollno:");
			int roll=sc.nextInt();
			boolean found=false;
			while(rs.next())
			{
				if(rs.getInt("rollno")==roll) {
					found=true;
					if(ch==1)
					{
						
						System.out.println("enter new name:");
						String name=sc.next();
						System.out.println("enter new marks:");
						int marks=sc.nextInt();
						rs.updateString("name", name);
						rs.updateInt("totmarks", marks);
						rs.updateRow();
						System.out.println("record UPDATEED ");
						}
					else if(ch==2) {
						rs.deleteRow();
						System.out.println("record deleted");
					}
					else
					{
						System.out.println("invalid choice");
					}
					break;
				}
			}if(!found)
				System.out.println("record not found");
			sc.close();
			con.close();
		}catch(Exception e) {
			System.out.println("error:"+e);
		}

}
}
