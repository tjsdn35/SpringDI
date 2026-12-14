package com.green.basic.tight;

public class CoffeeMaker {
	
	// Field
	//private  DripCoffeeMachine      dripCoffeeMachine;
	private  EspressoCoffeeMachine  espressoCoffeeMachine;
	
	// 생성자
	public  CoffeeMaker( ) {		
	//	this.dripCoffeeMachine = new DripCoffeeMachine();
		this.espressoCoffeeMachine = new EspressoCoffeeMachine();
	}
	
	// 메소드
	public  void  makeCoffee() {
		//System.out.println( dripCoffeeMachine.brew() );
		System.out.println( espressoCoffeeMachine.brew() );
	}
	
}





