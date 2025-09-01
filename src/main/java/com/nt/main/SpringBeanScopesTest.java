package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import com.nt.config.AppConfig;
import com.nt.ston.Printer;

public class SpringBeanScopesTest {

	public static void main(String[] args) 
	{
	  	try(AnnotationConfigApplicationContext ctx = 
	  			new AnnotationConfigApplicationContext(AppConfig.class))
	  	{
	  		//get spring bean class object reference
	  	   Printer p1=ctx.getBean("prn1",Printer.class);
	  	   Printer p11=ctx.getBean("prn1",Printer.class);
	  	 System.out.println(p1.hashCode()+ "  "+ p11.hashCode());
	  	
	  	/*   Printer p2=ctx.getBean("prn2",Printer.class);
	  	   Printer p22=ctx.getBean("prn2",Printer.class);
	  	   System.out.println("=========================================");
	  	   System.out.println(p2.hashCode()+ "   "+p22.hashCode());*/
	  	   
	  	   
	  	}
	  	catch(Exception e)
	  	{
	  		e.printStackTrace();
	  	}
	}

}
