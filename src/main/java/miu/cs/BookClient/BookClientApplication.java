package miu.cs.BookClient;

import miu.cs.BookClient.Service.BookApiClient;
import miu.cs.BookClient.dto.Book;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookClientApplication.class, args);
	}

    @Bean
    CommandLineRunner run(BookApiClient client) {
        return args -> {
            System.out.println("=== Adding a new book ===");
            client.addBook(new Book("9999", "Elijah Ayomide Ariyibi", "Cloud Patterns", 120.00));

            System.out.println("=== Getting all books ===");
            client.getAllBooks().forEach(System.out::println);

            System.out.println("=== Getting book 9999 ===");
            System.out.println(client.getBook("9999"));

            System.out.println("=== Updating book 9999 ===");
            client.updateBook("9999",
                    new Book("9999", "Elijah A. Ariyibi", "Cloud Patterns - Revised", 130.00));

            System.out.println("=== Deleting book 9999 ===");
            client.deleteBook("9999");

            System.out.println("=== Final list ===");
            client.getAllBooks().forEach(System.out::println);
        };
    }
}
