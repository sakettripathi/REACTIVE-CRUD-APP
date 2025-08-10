package com.example.reactive_project.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.reactive_project.entities.Book;
import com.example.reactive_project.repositories.BookRepository;
import com.example.reactive_project.services.BookService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookServiceImpl implements BookService {
	
	@Autowired
	private BookRepository bookRepository;

	@Override
	public Mono<Book> create(Book book) {
		Mono<Book> createdBook = bookRepository.save(book);
		return createdBook;
	}

	@Override
	public Flux<Book> getAll() {
		Flux<Book> allBooks = bookRepository.findAll();
		return allBooks;
	}

	@Override
	public Mono<Book> get(int bookId) {
		Mono<Book> book = bookRepository.findById(bookId);
		return book;
	}

	@Override
	public Mono<Book> update(Book book, int bookId) {
		Mono<Book> oldBook = bookRepository.findById(bookId);
		Mono<Book> updateBook = oldBook.flatMap(ob -> {
			ob.setAuthor(book.getAuthor());
			ob.setDescription(book.getDescription());
			ob.setName(book.getName());
			ob.setPublisher(book.getPublisher());
			return bookRepository.save(ob);
		});
		return updateBook;
	}

	@Override
	public Mono<Void> delete(int bookId) {
		//return bookRepository.findById(bookId).flatMap(book -> bookRepository.delete(book));
		return bookRepository.deleteById(bookId);
	}

	@Override
	public Flux<Book> search(String[] param) {
		String name = param[0];
		String author = param[1];
		return bookRepository.findByNameAndAuthor(name, author);
	}

}
