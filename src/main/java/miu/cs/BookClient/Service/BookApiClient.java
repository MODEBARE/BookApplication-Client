package miu.cs.BookClient.Service;


import miu.cs.BookClient.dto.Book;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class BookApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl = "http://localhost:8080/books";

    public BookApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Book> getAllBooks() {
        ResponseEntity<List<Book>> response = restTemplate.exchange(
                baseUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Book>>() {}
        );
        return response.getBody();
    }

    public Book getBook(String isbn) {
        return restTemplate.getForObject(baseUrl + "/" + isbn, Book.class);
    }

    public void addBook(Book book) {
        restTemplate.postForObject(baseUrl, book, Void.class);
    }

    public void updateBook(String isbn, Book book) {
        restTemplate.put(baseUrl + "/" + isbn, book);
    }

    public void deleteBook(String isbn) {
        restTemplate.delete(baseUrl + "/" + isbn);
    }
}

