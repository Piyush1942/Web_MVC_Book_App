package com.piyush.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.piyush.entity.Book;
import com.piyush.repo.BookRepoitory;

@Service
public class BookServiceImpl implements BookServise {
    
	@Autowired
	private BookRepoitory bookRpo; 
	
	@Override
	public List<Book> getAllBooks() {
		
		return bookRpo.findAll();
		
	}

	@Override
	public boolean saveBook(Book book) {
		
		Book savedBook = bookRpo.save(book);
		
		if(savedBook.getBookId()!=null) 
		{
			return true;
		}
		return false;
	}

	

	
}
