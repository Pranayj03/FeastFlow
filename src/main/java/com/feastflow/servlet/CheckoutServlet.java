package com.feastflow.servlet;
import com.feastflow.util.*;import javax.servlet.*;import javax.servlet.http.*;import javax.servlet.annotation.*;import java.io.*;import java.sql.*;import java.util.*;
@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException{
  if(!Auth.loggedIn(r)){s.sendRedirect("login.jsp");return;}
  Map<String,Integer> cart=(Map<String,Integer>)r.getSession().getAttribute("cart");if(cart==null||cart.isEmpty()){s.sendRedirect("cart.jsp");return;}
  try(Connection c=DB.get()){
   c.setAutoCommit(false);double total=0;Map<Long,double[]> rows=new LinkedHashMap<>();
   for(String k:cart.keySet()){long id=Long.parseLong(k);try(PreparedStatement p=c.prepareStatement("SELECT name,price FROM menu_items WHERE id=? AND is_available=1")){p.setLong(1,id);try(ResultSet x=p.executeQuery()){if(x.next()){double price=x.getDouble(2);rows.put(id,new double[]{cart.get(k),price});total+=price*cart.get(k);}}}}
   if(rows.isEmpty()){c.rollback();s.sendRedirect("cart.jsp");return;}
   long orderId;try(PreparedStatement p=c.prepareStatement("INSERT INTO orders(user_id,total,delivery_address,phone) VALUES(?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
    p.setLong(1,Auth.userId(r));p.setDouble(2,total);p.setString(3,r.getParameter("address"));p.setString(4,r.getParameter("phone"));p.executeUpdate();try(ResultSet k=p.getGeneratedKeys()){k.next();orderId=k.getLong(1);}
   }
   for(Map.Entry<Long,double[]> e:rows.entrySet())try(PreparedStatement p=c.prepareStatement("INSERT INTO order_items(order_id,menu_item_id,item_name,quantity,unit_price) SELECT ?,id,name,?,price FROM menu_items WHERE id=?")){
    p.setLong(1,orderId);p.setInt(2,(int)e.getValue()[0]);p.setLong(3,e.getKey());p.executeUpdate();
   }
   c.commit();r.getSession().removeAttribute("cart");s.sendRedirect("orders.jsp?placed="+orderId);
  }catch(Exception e){throw new IOException(e);}
 }
}
