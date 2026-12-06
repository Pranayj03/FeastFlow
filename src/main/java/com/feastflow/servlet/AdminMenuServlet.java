package com.feastflow.servlet;
import com.feastflow.util.*;import javax.servlet.*;import javax.servlet.http.*;import javax.servlet.annotation.*;import java.io.*;import java.nio.file.*;import java.sql.*;
@WebServlet("/admin/menu")
@MultipartConfig(maxFileSize=8*1024*1024,maxRequestSize=10*1024*1024)
public class AdminMenuServlet extends HttpServlet {
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException,ServletException{
  if(!Auth.admin(r)){s.sendError(403);return;}
  String name=r.getParameter("name"),desc=r.getParameter("description"),cat=r.getParameter("category");String price=r.getParameter("price"),id=r.getParameter("id");
  Part file=r.getPart("photo");String image=r.getParameter("existingImage");
  if(file!=null&&file.getSize()>0){String ext=file.getSubmittedFileName().toLowerCase().matches(".*\\.(png|jpg|jpeg|webp)$")?file.getSubmittedFileName().replaceAll("[^a-zA-Z0-9._-]","_"):"";if(ext.isEmpty()){s.sendError(400,"Use JPG, PNG or WEBP");return;}
   String dir=getServletContext().getRealPath("/uploads");new File(dir).mkdirs();String fn=System.currentTimeMillis()+"_"+ext;file.write(dir+File.separator+fn);image="uploads/"+fn;
  }
  try(Connection c=DB.get()){
   if("delete".equals(r.getParameter("action"))){try(PreparedStatement p=c.prepareStatement("DELETE FROM menu_items WHERE id=?")){p.setLong(1,Long.parseLong(id));p.executeUpdate();}}
   else if(id==null||id.isBlank()){try(PreparedStatement p=c.prepareStatement("INSERT INTO menu_items(name,description,price,category_id,image_path,is_veg) VALUES(?,?,?,?,?,?)")){p.setString(1,name);p.setString(2,desc);p.setBigDecimal(3,new java.math.BigDecimal(price));p.setLong(4,Long.parseLong(cat));p.setString(5,image);p.setBoolean(6,"on".equals(r.getParameter("veg")));p.executeUpdate();}}
   else{try(PreparedStatement p=c.prepareStatement("UPDATE menu_items SET name=?,description=?,price=?,category_id=?,image_path=?,is_veg=? WHERE id=?")){p.setString(1,name);p.setString(2,desc);p.setBigDecimal(3,new java.math.BigDecimal(price));p.setLong(4,Long.parseLong(cat));p.setString(5,image);p.setBoolean(6,"on".equals(r.getParameter("veg")));p.setLong(7,Long.parseLong(id));p.executeUpdate();}}
  }catch(Exception e){throw new ServletException(e);}s.sendRedirect("menu.jsp?saved=1");
 }
}
