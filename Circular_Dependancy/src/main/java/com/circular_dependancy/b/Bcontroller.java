package com.circular_dependancy.b;

import org.springframework.stereotype.Component;

import com.circular_dependancy.a.Acontroller;

@Component
public class Bcontroller {

//	@Autowired
	private Acontroller aController;

//	public Bcontroller(@Lazy Acontroller aController) {
//		this.aController = aController;
//	}
//	
	
	public void setA(Acontroller aController) {
		this.aController = aController;
	}
}
