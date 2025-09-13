package com.ng.main;

import java.io.File;

public class App 
{
    public static void main( String[] args ) 
    {
           File file = new File("D://iostream/sample.txt");
           if(file.exists()) {
        	   System.out.println("file is avaible at the specified location");
           }else {
        	   System.out.println("file is not not available at specified location");
           }
          try {
        	  if(file.createNewFile()) {
           	   System.out.println("file is created successfully");
              }else {
           	   System.err.println("file creation failed");
              }
          }catch(Exception e) {
        	  e.printStackTrace();
          }
    }
}
