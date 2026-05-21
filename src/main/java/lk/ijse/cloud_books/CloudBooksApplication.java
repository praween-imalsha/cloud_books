package lk.ijse.cloud_books;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDiscoveryClient
public class CloudBooksApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloudBooksApplication.class, args);
    }

}
