package test20260226;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			// 建议加上 allowPublicKeyRetrieval=true
//			String url = "jdbc:mysql://localhost:3306/testing_lab?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
			String url = "jdbc:mysql://localhost:3306/testing_lab";
			String user = "root";
			String password = "123456";

			Connection conn = DriverManager.getConnection(url, user, password);

			System.out.println("✅ MySQL 连接成功1111！");

			// 2. 执行查询 (注意数据库名要对)
			Statement stmt = conn.createStatement();
			
			
			
			ResultSet rs = stmt.executeQuery("SELECT sname, MARKS FROM testing_lab.student");
			while (rs.next()) {
				System.out.println("姓名: " + rs.getString("sname") + ", 分数: " + rs.getInt("MARKS"));
			}

			String s="insert into testing_lab.student value(109,\"dandan\",51)";
			stmt.execute(s);
			
			String s2="SELECT * FROM testing_lab.student where sname='dandan' ";
			ResultSet rs_s2=stmt.executeQuery(s2);
			
			while (rs_s2.next()) {
				System.out.println("dandan's score " + rs_s2.getInt("MARKS"));
			}
			
			String s3="delete from testing_lab.student where sname='dandan' and marks='51'";
			stmt.execute(s3);
			
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
