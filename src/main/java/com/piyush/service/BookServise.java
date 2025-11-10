package com.piyush.service;

import java.util.List;

import com.piyush.entity.Book;

public interface BookServise {
    
	public List<Book> getAllBooks();
	
	
	
	public boolean saveBook(Book book);
	
	
	
}
