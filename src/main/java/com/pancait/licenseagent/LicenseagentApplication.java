package com.pancait.licenseagent;



//import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class LicenseagentApplication {

	public static void main(String[] args) {
		//SpringApplication.run(LicenseagentApplication.class, args)
		new SpringApplicationBuilder(LicenseagentApplication.class)
		.headless(false)
		.run(args)	;
		
		System.out.println("License Agent is running..."	);
	}

}
