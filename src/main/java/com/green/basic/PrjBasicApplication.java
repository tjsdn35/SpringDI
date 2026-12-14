package com.green.basic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.green.basic.loose.CoffeeMaker;
import com.green.basic.loose.DripCoffeeMachine;
import com.green.basic.loose.EspressoCoffeeMachine;

//import com.green.basic.tight.CoffeeMaker;
//import com.green.basic.tight.DripCoffeeMachine;

@SpringBootApplication
public class PrjBasicApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrjBasicApplication.class, args);
		
		// tight
		// CoffeeMaker  coffeeMaker 	= new  CoffeeMaker();
		// coffeeMaker.makeCoffee();
		
		// loose
		DripCoffeeMachine  dripCoffeeMachine 
		   = new DripCoffeeMachine();
		EspressoCoffeeMachine  espressoCoffeeMachine
		   = new EspressoCoffeeMachine();
		
		// 메소드 연결
		CoffeeMaker   coffeeMaker
		//  = new CoffeeMaker( dripCoffeeMachine); 
		  = new CoffeeMaker( espressoCoffeeMachine); 
		//CoffeeMaker  coffeeMaker  = new CoffeeMaker();
		//coffeeMaker.setCoffeeMachine( dripCoffeeMachine );
		//coffeeMaker.setCoffeeMachine( espressoCoffeeMachine );
		coffeeMaker.makeCoffee();;
		
	}

}




