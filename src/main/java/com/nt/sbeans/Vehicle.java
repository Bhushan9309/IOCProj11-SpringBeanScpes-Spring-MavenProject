package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//Target Class
//@Component("vehicle")
@Component
// @Scope("singleton") -->For Singleton Scope (Create Single Object)
//@Scope("prototype")  //-->For Prototype Scope(Create Multiple Object)
@Scope("request")  //--> Only Used for Web Application Not Standalone Application So Here Not Allowed
public final class Vehicle {
	@Autowired  //Field Injection
	@Qualifier("dEngine")
	private IEngine engine;
	
	public Vehicle()
	{
		System.out.println("Vehicle : : 0 -param Constructor");
	}
	//business method
	public void journey(String startplace,String endplace)
	{ 
	     System.out.println("Journey Started at Place : "+startplace);	
	     engine.startEngine();
	     System.out.println("Journey is Going On");
	     engine.stopEngine();
	     System.out.println("Journey Stopped at Place : "+endplace);	
	     
	}

}
