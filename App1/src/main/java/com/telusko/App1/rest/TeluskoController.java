package com.telusko.App1.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeluskoController
{
	@Value("${msg}")
	private String msg;
	
	public TeluskoController()
	{
		System.out.println("Telusko bean created");
	}
	
	
	
	@GetMapping("/get-course")
	public String getCourseTiming()
	{
		return msg;
	}
	

}
