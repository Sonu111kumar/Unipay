package com.transaction.transactionengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TransactionengineApplication {

	public static void main(String[] args) {
		SpringApplication.run(TransactionengineApplication.class, args);
		System.out.println("running transaction engine running");
	}

}
