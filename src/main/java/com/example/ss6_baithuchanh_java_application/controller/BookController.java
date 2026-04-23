package com.example.ss6_baithuchanh_java_application.controller;

import com.example.ss6_baithuchanh_java_application.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    @GetMapping
    public String showBookList(Model model) {
        model.addAttribute("pageTitle", "Danh sach sach");
        model.addAttribute("books", sampleBooks());
        return "books/list";
    }

    @GetMapping("/{id}")
    public String showBookDetail(@PathVariable("id") int id, Model model) {
        return renderBookDetail(id, model);
    }

    @GetMapping("/detail")
    public String showBookDetailByParam(@RequestParam("id") int id, Model model) {
        return renderBookDetail(id, model);
    }

    private List<Book> sampleBooks() {
        return List.of(
                new Book(1, "Clean Code", "Robert C. Martin", 285000),
                new Book(2, "Effective Java", "Joshua Bloch", 360000),
                new Book(3, "Spring in Action", "Craig Walls", 420000),
                new Book(4, "Head First Design Patterns", "Eric Freeman", 315000)
        );
    }

    private String renderBookDetail(int id, Model model) {
        Book selectedBook = sampleBooks().stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Khong tim thay sach"));

        model.addAttribute("pageTitle", "Chi tiet sach");
        model.addAttribute("book", selectedBook);
        return "books/detail";
    }
}
