package com.nt.config;

import java.util.Date;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.nt.ston.Printer;

@Configuration
//@ComponentScan( basePackages = { "com.nt.sbeans","com.nt.ston"})
@ComponentScan(basePackages = "com.nt") //common package for com.nt.sbeans and com.nt.ston
public class AppConfig 
{
  //@Bean(name="dt1")
	@Bean
  @Scope("singleton")
  public Date createDate1()
  {
	return new Date();
	  
  }
  //@Bean(name="dt2")
	@Bean
  @Scope("singleton")
  public Date createDate2()
  {
	return new Date();
  }
  //In Annotation Driven Configurations Only Follows The Factory Method Based Instantation To get Singleton Scope beans
  //In Case 1 Time In Annotation Driven Configurations Not Follows The Factory Method Based Instantation To get prototype Scope beans 
  // In Case 1 Time Comment On Below Code 
  /*
  @Bean(name="prn1")
  @Scope("singleton")
  public Printer createPrinter1()
  {
	return Printer.getInstance();
	  
  }
  @Bean(name="prn2")
  @Scope("singleton")
  public Printer createPrinter2()
  {
	return Printer.getInstance();
	  
  }*/
//In Case 2 Time In Annotation Driven Configurations  Follows The Factory Method Based Instantation To get Singleton Scope beans Using @Bean Methods Of @Configuration Class With Using  Scope is "prototype" --> Here 4 time Static method called  becoz every time ct.getBean() called (internally one object is created for Two diff bean id)
  //Without Using Scope is "prototype" --> Here 2 times Static method called (Internally One Object is created for  Two  diff bean id)
  // In Case 2 Time UnComment On Below Code 
  @Bean(name="prn1")
  @Scope("prototype")
  public Printer createPrinter1()
  {
	return Printer.getInstance();
	  
  }/*
  @Bean(name="prn2")
  @Scope("prototype")
  public Printer createPrinter2()
  {
	return Printer.getInstance();
	  
  }*/
}
