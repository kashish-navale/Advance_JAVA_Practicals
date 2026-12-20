package Assignment_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Savepoint;
import java.util.Scanner;

public class SetCb {
	public static void main(String[] args) {
		Connection con=null;
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver loaded sucessfully!!");
			con=DriverManager.getConnection("jdbc:postgresql://localhost/tybcs","postgres"," ");
			System.out.println("connection created sucessfully!!");
			con.setAutoCommit(false);
			System.out.println("enter employee id:");
			int eid=sc.nextInt();
			System.out.println("enter employee name:");
			String ename=sc.next();
			System.out.println("enter employee salary:");
			Float esal=sc.nextFloat();
			System.out.println("enter employee department:");
			String edpt=sc.next();
			PreparedStatement ps=con.prepareStatement("insert into employee values(?,?,?,?)");
			ps.setInt(1, eid);
			ps.setString(2, ename);
			ps.setFloat(3, esal);
			ps.setString(4, edpt);
            ps.executeUpdate();
            System.out.println("first record inserted ");
//            save point
            Savepoint sp=con.setSavepoint();
            System.out.println("save point created ");
//           update 
            System.out.println("enter employee id to update:");
			int eid2=sc.nextInt();
			System.out.println("enter new employee salary:");
			float esal2=sc.nextFloat();
			PreparedStatement ps2=con.prepareStatement("update employee set esal=? where eid=?");
			ps2.setFloat(1, esal2);
			ps2.setInt(2, eid2);
			int a=ps2.executeUpdate();
			if(a>0)
			{
	            System.out.println("record updated ");
			}else {
	            System.out.println(" record not found ");
	
			}
//			roll back to save point
//			con.rollback(sp);
            System.out.println("rolled back to savepoint");
            con.commit();
            System.out.println("commited");
con.close();
sc.close();
	}catch(Exception e) {
        System.out.println("error:"+e);
	}

}
}
