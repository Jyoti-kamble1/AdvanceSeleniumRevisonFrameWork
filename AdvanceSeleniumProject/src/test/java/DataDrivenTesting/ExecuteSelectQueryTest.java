package DataDrivenTesting;

import static org.testng.Assert.fail;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;

public class ExecuteSelectQueryTest {
@Test
	public  void nameCheck() throws SQLException
	{
		String expectedName = "ram22";
		boolean flag=false;
		Driver driverref = new Driver();
		DriverManager.registerDriver(driverref);
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/xyz", "root", "root");
		System.out.println("====================connected==================");
		
		Statement stat = conn.createStatement();
		ResultSet result = stat.executeQuery("select * from student2");
		while(result.next())
		{
			String actualName=result.getString(2);
			if(expectedName.equals(actualName))
					{
					flag=true;
					System.out.println(expectedName+"is avilable");
					}
		}
		if(flag==false)
		{
			System.out.println(expectedName+"is not avilable");
			Assert.fail();
		}
		conn.close();
		

	}

}
