package com.feastflow.util;
import java.sql.*;
public class DB {
 private static final String URL=System.getenv().getOrDefault("DB_URL","jdbc:mysql://localhost:3309/feastflow?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
 private static final String USER=System.getenv().getOrDefault("DB_USER","root");
 private static final String PASS=System.getenv().getOrDefault("DB_PASSWORD","Jadhav@2006");
 static { try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch(Exception e){ throw new ExceptionInInitializerError(e); } }
 public static Connection get() throws SQLException { return DriverManager.getConnection(URL,USER,PASS); }
}
