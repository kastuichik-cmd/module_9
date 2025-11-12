package com.traineeship.module_9.service;


import com.traineeship.module_9.model.entity.Book;
import com.traineeship.module_9.exception.BookNotFoundException;
import com.traineeship.module_9.model.request.BookRequest;
import com.traineeship.module_9.repository.BookRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {

    public final BookRepository bookRepository;

    public Book findById(long id){
        if (id < 0 || id > 200){
            throw new BookNotFoundException("Неверно задан id книги");
        }
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Книга с id: " + id + "не найдена."));
    }

    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    public Book createBook(@Valid BookRequest request) {
        Book book = new Book();
        book.setTitle(request.title());
        return bookRepository.save(book);
    }
}


