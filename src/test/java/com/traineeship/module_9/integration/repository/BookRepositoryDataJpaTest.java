package com.traineeship.module_9.integration.repository;

import com.traineeship.module_9.model.entity.Book;
import com.traineeship.module_9.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class BookRepositoryDataJpaTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void save_shouldPersistEntity_andFindByIdShouldReturnIt() {
        Book book = new Book();
        book.setTitle("Гарри Поттер");

        book = bookRepository.save(book);
        Optional<Book> foundBook = bookRepository.findById(book.getId());

        assertTrue(foundBook.isPresent());
        assertEquals("Гарри Поттер", foundBook.get().getTitle());
        assertEquals(book.getId(), foundBook.get().getId());
    }
}

