package com.circular_dependancy.a;

import org.springframework.stereotype.Component;

import com.circular_dependancy.b.Bcontroller;

@Component
public class Acontroller {
	
//	@Autowired
	private Bcontroller bController;
	
//	public Acontroller(@Lazy Bcontroller bController) {
//		this.bController = bController;
//	}
	
	
	public void setB(Bcontroller bController) {
		this.bController = bController;
	}

}
