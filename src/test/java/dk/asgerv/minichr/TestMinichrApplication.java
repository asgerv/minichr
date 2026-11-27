package dk.asgerv.minichr;

import org.springframework.boot.SpringApplication;

public class TestMinichrApplication {

	public static void main(String[] args) {
		SpringApplication.from(MinichrApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
