package com.example.demo.Controller;

import com.example.demo.Model.BookModel;
import com.example.demo.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookViewController {
    @Autowired
    private BookService bookService;

    // Hiển thị danh sách sách
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "Books";
    }

    // Hiển thị form thêm sách
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new BookModel());
        return "AddBook";
    }

    // Xử lý thêm sách
    @PostMapping("/add")
    public String addBook(@ModelAttribute BookModel book) {
        // Tự tăng id
        int newId = bookService.getAllBooks().stream().mapToInt(BookModel::getId).max().orElse(0) + 1;
        book.setId(newId);
        bookService.addBook(book);
        return "redirect:/books";
    }

    // Hiển thị form sửa sách
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        BookModel book = bookService.getBookById(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("book", book);
        return "EditBook";
    }

    // Xử lý sửa sách
    @PostMapping("/edit/{id}")
    public String editBook(@PathVariable int id, @ModelAttribute BookModel book) {
        bookService.updateBook(id, book);
        return "redirect:/books";
    }

    // Hiển thị xác nhận xóa
    @GetMapping("/delete/{id}")
    public String showDeleteForm(@PathVariable int id, Model model) {
        BookModel book = bookService.getBookById(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("book", book);
        return "DeleteBook";
    }

    // Xử lý xóa sách
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
