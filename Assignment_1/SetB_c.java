package Assignment_1;
import java.sql.*;
import java.util.*;
public class SetBc {

	public static void main(String[] args) {
		Connection con=null;
		Statement stmt=null;
		try {
		Class.forName("org.postgresql.Driver");
		System.out.println("Driver loaded sucessfully!!");
		con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
		System.out.println("connection crpublic class display extendseated sucessfully!!");
		stmt=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
		ResultSet rs=stmt.executeQuery("select * from employee");
		Scanner sc=new Scanner(System.in);
		int ch;
		do{
			System.out.println("1.forward");
			System.out.println("2.backward");
			System.out.println("3.first");
			System.out.println("4.last");
			System.out.println("5.specific row");
			System.out.println("6.exit");
			System.out.println("enter your choice:");
			ch=sc.nextInt();
			switch(ch)
			{
			case 1:
				if(rs.next())
					display(rs);
				else
					System.out.println("no records");
				break;
			case 2:
				if(rs.previous())
					display(rs);
				else
					System.out.println("no records");
				break;
			case 3:
				if(rs.first())
					display(rs);
				else
					System.out.println("no records");
				break;
			case 4:
				if(rs.last())
					display(rs);
				else
					System.out.println("no records");
				break;
			case 5:
				System.out.println("enter the row number:");
				int n=sc.nextInt();
				if(rs.absolute(n))
					display(rs);
				else
					System.out.println("no records found");
				break;
			case 6:
				System.out.println("exit");
				break;
            default: 
        		System.out.println("invalid choice");
        		break;
			}
		}while(ch!=6);
		sc.close();
		con.close();
	}catch(Exception e) {
		System.out.println("error:"+e);
	}
	}
 static void display(ResultSet rs) throws SQLException{
		System.out.println("emp id:"+rs.getInt("eid"));
		System.out.println("emp name:"+rs.getString("ename"));	
		System.out.println("emp salary:"+rs.getDouble("esal"));
		System.out.println("emp dept:"+rs.getString("edpt"));
 }
}
