package com.example.filterAndInterceptor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*✔ Filter – runs before Spring MVC
✔ Interceptor – runs before & after controller
Client → Filter → Interceptor → Controller → Interceptor → Filter*/
@SpringBootApplication
public class FilterAndInterceptorApplication {

	public static void main(String[] args) {
		SpringApplication.run(FilterAndInterceptorApplication.class, args);
	}

}
