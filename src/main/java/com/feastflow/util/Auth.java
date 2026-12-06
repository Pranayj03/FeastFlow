package com.feastflow.util;
import javax.servlet.http.*;
public class Auth {
 public static Long userId(HttpServletRequest r){ Object x=r.getSession().getAttribute("userId"); return x instanceof Long?(Long)x:null; }
 public static boolean admin(HttpServletRequest r){ return "ADMIN".equals(r.getSession().getAttribute("role")); }
 public static boolean loggedIn(HttpServletRequest r){ return userId(r)!=null; }
}
