package com.feastflow.servlet;
import javax.servlet.*;import javax.servlet.http.*;import javax.servlet.annotation.*;import java.io.*;import java.util.*;
@WebServlet("/cart")
public class CartServlet extends HttpServlet {
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException{
  HttpSession session=r.getSession(); Map<String,Integer> cart=(Map<String,Integer>)session.getAttribute("cart");if(cart==null)cart=new LinkedHashMap<>();
  String id=r.getParameter("itemId"),action=r.getParameter("action");
  if("remove".equals(action))cart.remove(id);else if(id!=null){int q=cart.getOrDefault(id,0)+1;cart.put(id,q);}
  session.setAttribute("cart",cart);s.sendRedirect("cart.jsp");
 }
}
