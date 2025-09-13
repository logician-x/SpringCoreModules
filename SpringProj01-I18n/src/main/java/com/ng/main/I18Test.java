package com.ng.main;


import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ng.config.AppConfig;

public class I18Test {

			public static void main(String[] args) {
						
						try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
								Scanner sc = new Scanner(System.in)){
								
								System.out.println("enter the language code::");
								String lcode = sc.next();
								System.out.println("enter the country code::");
								String country_code = sc.next();
							   Locale local = new Locale(lcode,country_code);
							   String msg1 =    ctx.getMessage("welcome.msg" , new String[] {}, "msg1", local);
							   String msg2 =    ctx.getMessage("wish.msg" , new String[] {}, "msg2", local);
							   String msg3 =    ctx.getMessage("goodbye.msg" , new String[] {}, "msg3", local);
							   String msg4 =    ctx.getMessage("angry.msg" , new String[] {}, "msg4", local);
							   	Thread t = new Thread();
							   	
							    System.out.println(msg1+" "+msg2+" "+msg3+" "+msg4);
						}catch(Exception e) {
							e.printStackTrace();
						}
						
							
				
			}
	
}	
