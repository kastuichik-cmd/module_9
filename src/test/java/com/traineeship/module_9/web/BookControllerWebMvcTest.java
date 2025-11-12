package com.traineeship.module_9.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.traineeship.module_9.model.entity.Book;
import com.traineeship.module_9.controller.BookController;
import com.traineeship.module_9.model.request.BookRequest;
import com.traineeship.module_9.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BookController.class)
class BookControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private BookService bookService;

    @Test
    void getBook_shouldReturnJson_whenServiceFindsEntity() throws Exception {
        when(bookService.findById(1L)).thenReturn(new Book(1L, "Гарри Поттер"));

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Гарри Поттер"));
    }

    @Test
    void createBook_shouldReturnCreated_whenPayloadIsValid() throws Exception {
        BookRequest request = new BookRequest("Властелин колец");
        Book book = new Book(1L, "Властелин колец");

        when(bookService.createBook(request)).thenReturn(book);

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Властелин колец"));
    }

    @Test
    void createBook_shouldReturnBadRequest_whenPayloadIsInvalid() throws Exception {
        BookRequest invalidRequest = new BookRequest("");

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }
}

