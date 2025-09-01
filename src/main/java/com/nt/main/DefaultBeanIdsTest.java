package com.nt.main;

import java.util.Date;
import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.Vehicle;

public class DefaultBeanIdsTest {

	public static void main(String[] args) 
	{
	  	try(AnnotationConfigApplicationContext ctx = 
	  			new AnnotationConfigApplicationContext(AppConfig.class))
	  	{
	  		System.out.println("bean ids : "+Arrays.toString(ctx.getBeanDefinitionNames()));
	  		Vehicle v1 = ctx.getBean("vehicle",Vehicle.class);
	  		v1.journey("Hyd","Goa");
	  		System.out.println("====================");
	  		System.out.println(v1);
	  		System.out.println("---------------------");
	  		Date d1 = ctx.getBean("createDate1",Date.class);
	  		System.out.println("d1===>"+d1);
	  	}
	}

}
