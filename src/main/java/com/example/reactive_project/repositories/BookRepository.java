package com.example.reactive_project.repositories;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.example.reactive_project.entities.Book;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface BookRepository extends ReactiveCrudRepository<Book, Integer>{
//	Mono<Book> findByName(String name);
//	
//	Flux<Book> findByAuthor(String author);
//	
//	Flux<Book> findByPublisher(String publisher);
	
	@Query("select * from book_details where name=:name")
	Flux<Book> getAllBooksByAuthor(String name);
	
	Flux<Book> findByNameAndAuthor(String name, String author);

}
