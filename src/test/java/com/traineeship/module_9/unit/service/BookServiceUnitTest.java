package com.traineeship.module_9.unit.service;

import com.traineeship.module_9.exception.BookNotFoundException;
import com.traineeship.module_9.model.entity.Book;
import com.traineeship.module_9.repository.BookRepository;
import com.traineeship.module_9.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceUnitTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book testBook;

    @BeforeEach
    void setUp() {
        testBook = new Book(1L, "Гарри Поттер");
    }

    @Test
    void findById_shouldThrowException_whenIdIsOutOfSupportedRange() {
        assertThrows(BookNotFoundException.class, () -> bookService.findById(300));
    }

    @Test
    void findById_shouldReturnBook_whenRepositoryReturnsEntity() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));

        Book resultBook = bookService.findById(1L);

        assertEquals(testBook.getId(), resultBook.getId());
        assertEquals(testBook.getTitle(), resultBook.getTitle());
    }

    @Test
    void deleteById_shouldDelegateToRepository_oncePerInvocation() {
        bookService.deleteById(1L);

        verify(bookRepository, times(1)).deleteById(1L);
        verifyNoMoreInteractions(bookRepository);
    }
}

