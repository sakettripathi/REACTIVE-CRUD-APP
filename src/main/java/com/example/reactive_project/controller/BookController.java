package com.example.reactive_project.controller;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reactive_project.entities.Book;
import com.example.reactive_project.serviceimpl.BookServiceImpl;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/books")
public class BookController {
	@Autowired
	private BookServiceImpl bookservice;
	
	//create
	@PostMapping
	public Mono<Book> create(@RequestBody Book book){
		System.out.println(Thread.currentThread().getName());
		return bookservice.create(book).doOnNext(data ->{
			System.out.println(Thread.currentThread().getName());
		});
	}
	
	//get all books
	@GetMapping
	public Flux<Book> getAll(){
		return bookservice.getAll();
		//return bookservice.getAll().delayElements(Duration.ofSeconds(2)).log();
	}
	
	//get single book
	@GetMapping("/{bid}")
	public Mono<Book> get(@PathVariable("bid") int bookId){
		return bookservice.get(bookId);
	}
	
	//update
	@PutMapping("/{bookId}")
	public Mono<Book> update(@RequestBody Book book, @PathVariable int bookId){
		return bookservice.update(book, bookId);
	}
	
	//delete
	@DeleteMapping("/{bookd}")
	public Mono<Void> delete(@PathVariable int bookId){
		return bookservice.delete(bookId);
	}
	
	@GetMapping("/search")
	public Flux<Book> searchBook(@RequestBody String[] param) {
		return bookservice.search(param);
	}
	

}
