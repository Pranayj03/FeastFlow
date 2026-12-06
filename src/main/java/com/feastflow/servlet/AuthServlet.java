package com.feastflow.servlet;
import com.feastflow.util.DB; import org.mindrot.jbcrypt.BCrypt;
import javax.servlet.*; import javax.servlet.http.*; import javax.servlet.annotation.*; import java.io.*; import java.sql.*;
@WebServlet({"/login","/register","/logout"})
public class AuthServlet extends HttpServlet {
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException{
  String path=r.getServletPath(),email=r.getParameter("email"),pass=r.getParameter("password");
  try(Connection c=DB.get()){
   if("/register".equals(path)){
    String name=r.getParameter("name"),phone=r.getParameter("phone");
    try(PreparedStatement p=c.prepareStatement("INSERT INTO users(name,email,phone,password_hash) VALUES(?,?,?,?)")){
     p.setString(1,name);p.setString(2,email);p.setString(3,phone);p.setString(4,BCrypt.hashpw(pass,BCrypt.gensalt()));p.executeUpdate();
    } s.sendRedirect("login.jsp?registered=1"); return;
   }
   try(PreparedStatement p=c.prepareStatement("SELECT id,name,password_hash,role FROM users WHERE email=?")){
    p.setString(1,email);try(ResultSet rs=p.executeQuery()){if(rs.next()&&BCrypt.checkpw(pass,rs.getString("password_hash"))){
     HttpSession session=r.getSession();session.setAttribute("userId",rs.getLong("id"));session.setAttribute("userName",rs.getString("name"));session.setAttribute("role",rs.getString("role"));
     s.sendRedirect("ADMIN".equals(rs.getString("role"))?"admin/dashboard.jsp":"index.jsp");return;
    }}
   } s.sendRedirect("login.jsp?error=1");
  }catch(Exception e){throw new IOException(e);}
 }
 protected void doGet(HttpServletRequest r,HttpServletResponse s)throws IOException{r.getSession().invalidate();s.sendRedirect("index.jsp");}
}
