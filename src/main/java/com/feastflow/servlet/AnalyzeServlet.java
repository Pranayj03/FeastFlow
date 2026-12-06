package com.feastflow.servlet;
import com.feastflow.util.Auth;import com.google.gson.*;import javax.servlet.*;import javax.servlet.http.*;import javax.servlet.annotation.*;import java.io.*;import java.net.*;import java.nio.file.*;import java.util.*;
@WebServlet("/admin/analyze")
@MultipartConfig(maxFileSize=8*1024*1024)
public class AnalyzeServlet extends HttpServlet {
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException,ServletException{
  if(!Auth.admin(r)){s.sendError(403);return;}Part part=r.getPart("photo");if(part==null||part.getSize()==0){s.sendError(400,"Choose an image");return;}
  String type=part.getContentType();if(type==null||!type.startsWith("image/")){s.sendError(400,"Image required");return;}
  byte[] bytes=part.getInputStream().readAllBytes();String ext=part.getSubmittedFileName().replaceAll("[^a-zA-Z0-9._-]","_");
  String dir=getServletContext().getRealPath("/uploads");new File(dir).mkdirs();String fn=System.currentTimeMillis()+"_"+ext;Files.write(Paths.get(dir,fn),bytes);
  String api=System.getenv("GEMINI_API_KEY");String result="{\"name\":\"New menu item\",\"category\":\"Choose category\",\"description\":\"Add a short description after reviewing the photo\",\"note\":\"Photo saved. Set GEMINI_API_KEY on the server to enable AI suggestions.\"}";
  if(api!=null&&!api.isBlank())try{
   String mime=type;String data=Base64.getEncoder().encodeToString(bytes);
   JsonObject inline=new JsonObject();inline.addProperty("mimeType",mime);inline.addProperty("data",data);
   JsonObject textPart=new JsonObject();textPart.addProperty("text","Look at this food photo. Return JSON only with keys name, category, description. Do not estimate price; leave pricing to the restaurant admin.");
   JsonArray parts=new JsonArray();parts.add(textPart);JsonObject imagePart=new JsonObject();imagePart.add("inlineData",inline);parts.add(imagePart);
   JsonObject content=new JsonObject();content.add("parts",parts);JsonArray contents=new JsonArray();contents.add(content);JsonObject body=new JsonObject();body.add("contents",contents);
   HttpURLConnection con=(HttpURLConnection)new URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="+URLEncoder.encode(api,"UTF-8")).openConnection();
   con.setRequestMethod("POST");con.setDoOutput(true);con.setRequestProperty("Content-Type","application/json");con.getOutputStream().write(body.toString().getBytes("UTF-8"));
   String response=new String(con.getInputStream().readAllBytes(),"UTF-8");JsonObject root=JsonParser.parseString(response).getAsJsonObject();
   String out=root.getAsJsonArray("candidates").get(0).getAsJsonObject().getAsJsonObject("content").getAsJsonArray("parts").get(0).getAsJsonObject().get("text").getAsString();
   result=out.replaceAll("(?s)```(?:json)?|```","").trim();
  }catch(Exception ex){result="{\"name\":\"Review image manually\",\"category\":\"Choose category\",\"description\":\"AI analysis was unavailable.\",\"note\":\"Image saved; verify details manually.\"}";}
  r.setAttribute("photoPath","uploads/"+fn);r.setAttribute("analysis",result);r.getRequestDispatcher("/admin/analyze-result.jsp").forward(r,s);
 }
}
