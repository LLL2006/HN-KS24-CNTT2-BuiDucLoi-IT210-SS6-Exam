package com.restaurant.it210ss6exam.controller;

import com.restaurant.it210ss6exam.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private static List<Book> books = new ArrayList<>();

    static {
        books.add(new Book(1, "Lập trình Java", "James", 150000));
        books.add(new Book(2, "Spring MVC căn bản", "John Doe", 320000));
        books.add(new Book(3, "Thymeleaf Mastery", "Anne", 450000));
        books.add(new Book(4, "Cấu trúc dữ liệu", "Robert", 200000));
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("bookList", books);
        return "book/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable("id") int id, Model model) {
        Book found = books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
        model.addAttribute("book", found);
        return "book/detail";
    }
}