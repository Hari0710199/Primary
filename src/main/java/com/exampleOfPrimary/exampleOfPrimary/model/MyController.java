package com.exampleOfPrimary.exampleOfPrimary.model;

import org.springframework.stereotype.Component;

@Component

public class MyController {
	private final MyService myService;

	public MyController(MyService myService) {
		this.myService = myService;
	}

	public void doSomething() {
		System.out.println(myService.serve());
	}
}