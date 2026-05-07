package controller;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Primary
@Component
public class Airtel implements sim {

	@Override
	public void add() {
		// TODO Auto-generated method stub
		System.out.println("airtel is inserted here");
		
	}
	


}
