package com.basicjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {

	public static void main(String[] args){
		
		System.out.println("Main method started");
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "725062");
		
		
		Statement stat=con.createStatement();
		
//		int n1=stat.executeUpdate("insert into student values(104,'sudan',56)");
//		int n=stat.executeUpdate("update student set sname='sudher' where stno=104");
		
		int n=stat.executeUpdate("delete from student where stno=103");
		
		if(n>0) {
			System.out.println(n+" rows effected");
		}else {
			System.out.println("something went wrong");
		}
		
		
		ResultSet rs=stat.executeQuery("select * from student");
		
		while(rs.next()) {
			System.out.print(rs.getInt("stno")+" ");
			System.out.print(rs.getString("sname")+" ");
			System.out.print(rs.getInt(3)+" ");
			System.out.println();
		}
		
		
		
		con.close();
		
		
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("Main method ended");
	}

}
