package DataDrivenTesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class SampleTest 
{
	public static void main(String args []) throws SQLException
	{
		//step1 load/register the database 
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		
		//step2 connect to db
	   Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/xyz","root","root");
	   System.out.println("==========connection is done===================");
	  Statement stat = conn.createStatement();
	  ResultSet resultset=stat.executeQuery("select * from student");
	  while (resultset.next())
	  {
		  System.out.println(resultset.getString(1) + "\t" +resultset.getString(2));
	  }
	}

}
