package DataDrivenTesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DbConnecttion {

	public static void main(String[] args) throws SQLException 
	{
		//1. load driver 
		//Driver driverRef=new Driver();
		com.mysql.jdbc.Driver driverRef = new com.mysql.jdbc.Driver();
		DriverManager.registerDriver(driverRef);
		
		//2.connect to db
		Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/xyz", "root", "root");
		
		System.out.println("======================connected======================");
		//3.create sql statement 
		Statement sts = conn.createStatement();
		//4.execute query 
		
		//sts.executeUpdate("insert into student2 values (105,\"rahim\")");
		ResultSet rset = sts.executeQuery("select * from student2");
		while(rset.next())
		{
			System.out.println(rset.getString(1)+"\t"+rset.getString(2));
		}
		//5.close 
		conn.close();

	}

}
