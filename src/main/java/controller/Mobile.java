package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Mobile {
	
	
	//this is varibale dependencie injection 
//	@Qualifier("airtel")
//	@Autowired
//	sim s;
	
	
	//this is setter dependencie inejction here
//      sim s;
//      @Qualifier("airtel")
//       @Autowired
//	  public void setS(sim s) {
//		  this.s = s;
//	  }

	
	
	sim s;
	public Mobile(sim s) {
		super();
		this.s = s;
	}

	void insert() {
		s.add();
	}
	

	

}
