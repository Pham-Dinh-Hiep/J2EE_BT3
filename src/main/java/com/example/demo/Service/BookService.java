package com.example.demo.Service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.Model.BookModel;

@Service
public class BookService {
	private List<BookModel> books = new ArrayList<>();

	// Pre-populate with 3 sample books
	{
		books.add(new BookModel(1, "Effective Java", "Joshua Bloch"));
		books.add(new BookModel(2, "Clean Code", "Robert C. Martin"));
		books.add(new BookModel(3, "Java Concurrency in Practice", "Brian Goetz"));
	}

	public List<BookModel> getAllBooks() {
		return books;
	}

	public BookModel getBookById(int id) {
		return books.stream().filter(book -> book.getId() == id).findFirst().orElse(null);
	}

	public void addBook(BookModel book) {
		books.add(book);
	}

	public void updateBook(int id, BookModel updatedBook) {
		books.stream()
			.filter(book -> book.getId() == id)
			.findFirst()
			.ifPresent(book -> {
				book.setTitle(updatedBook.getTitle());
				book.setAuthor(updatedBook.getAuthor());
			});
	}

	public void deleteBook(int id) {
		books.removeIf(book -> book.getId() == id);
	}
}

