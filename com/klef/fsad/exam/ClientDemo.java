package com.klef.fsad.exam;

import java.sql.*;

public class ClientDemo
{
  public static void main(String[] args)
  {
    try
    {
      Class.forName("com.mysql.cj.jdbc.Driver");
      Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/fsadexam","root","root");

      // Insert
      PreparedStatement pst = con.prepareStatement(
        "insert into inventory(name,description,date,status) values(?,?,?,?)");
      pst.setString(1,"Laptop");
      pst.setString(2,"Dell Laptop");
      pst.setString(3,"2026-03-10");
      pst.setString(4,"Available");
      pst.executeUpdate();
      System.out.println("Inserted");

      // Delete
      PreparedStatement pst2 = con.prepareStatement(
        "delete from inventory where id=?");
      pst2.setInt(1,1);
      pst2.executeUpdate();
      System.out.println("Deleted");

      con.close();
    }
    catch(Exception e){ System.out.println(e); }
  }
}