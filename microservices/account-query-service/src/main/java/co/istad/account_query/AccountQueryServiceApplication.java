package co.istad.account_query;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "co.istad.account_query")
public class AccountQueryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountQueryServiceApplication.class, args);
	}

}
