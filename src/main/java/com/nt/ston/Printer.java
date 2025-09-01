package com.nt.ston;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//Singleton Java Class
//@Component("prn1")
//Case1--Below
//@Scope("prototype")//-->Use Here Prototype Scope(Create Multiple Object) At Class Level Using @Component Annotation Spring bean id of Singleton Java Class
//Case2--Below --To Comment The @Scope("prototype")
//@Scope("prototype")
public class Printer 
{
      private static Printer INSTANCE; //private static reference variable of current class type
      
      //private constructor
      private Printer()
      {
    	  System.out.println("Printer : : 0-param constructor");
      }
      //static factory method having singleton logic
      public static Printer getInstance() {
    	  System.out.println("Printer.getInstance()");
    	  if(INSTANCE==null)
    		  INSTANCE= new Printer();
    	  
    	  return INSTANCE;
      }
      
      //business method
      public void printMessage(String msg) {
    	  System.out.println("Printer.printMessage()");
    	  System.out.println(msg);
      }
      
}
