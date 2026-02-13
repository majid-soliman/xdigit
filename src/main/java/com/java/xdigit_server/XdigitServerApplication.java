package com.java.xdigit_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class XdigitServerApplication {
    //Main
	public static void main(String[] args) {
		SpringApplication.run(XdigitServerApplication.class, args);
	}

}
