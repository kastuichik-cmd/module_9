package com.traineeship.module_9.integration.api;

import com.traineeship.module_9.model.entity.Book;
import com.traineeship.module_9.repository.BookRepository;
import com.traineeship.module_9.model.request.BookRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BookControllerSpringBootTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void createBook_shouldPersistEntity_whenRequestIsValid() {
        BookRequest request = new BookRequest("Гарри Поттер");
        String url = "http://localhost:" + port + "/api/books";

        ResponseEntity<Book> response = testRestTemplate.postForEntity(url, request, Book.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getTitle()).isEqualTo("Гарри Поттер");

        assertThat(bookRepository.findAll()).hasSize(1);
        assertThat(bookRepository.findAll().get(0).getTitle()).isEqualTo("Гарри Поттер");
    }
}

