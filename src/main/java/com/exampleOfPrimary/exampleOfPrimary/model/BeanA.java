package com.exampleOfPrimary.exampleOfPrimary.model;

import org.springframework.stereotype.Component;

@Component
	public class BeanA implements MyService {
	    @Override
	    public String serve() {
	        return "BeanA is serving!";
	    }
	}



