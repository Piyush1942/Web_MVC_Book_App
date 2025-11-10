package com.piyush.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.piyush.entity.Book;

public interface BookRepoitory extends JpaRepository<Book, Integer>{
     
	
}
