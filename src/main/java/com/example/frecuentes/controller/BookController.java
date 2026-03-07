package com.example.frecuentes.controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.frecuentes.entity.Book;
import com.example.frecuentes.repository.BookRepository;

@Controller
public class BookController {
	
	private final BookRepository bookRepository;
	
	public BookController(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	@QueryMapping
	public List<Book> allBooks(){
		return bookRepository.findAll();
	}
	
	@QueryMapping
	public Book bookById(@Argument Long id) {
		return bookRepository.findById(id).orElse(null);
	}
	
	@MutationMapping
	public Book createBook(@Argument String title, @Argument String author) {
		Book book = new Book(title, author);
		return bookRepository.save(book);
	}
	
	
}
