package com.feastflow.model;
public class MenuItem {
 public long id; public String name,description,imagePath,category; public double price; public boolean veg;
 public MenuItem(long id,String n,String d,double p,String img,String cat,boolean v){this.id=id;name=n;description=d;price=p;imagePath=img;category=cat;veg=v;}
}
