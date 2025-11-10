package com.piyush.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@ToString
@Table(name="BooksInfo")
public class Book {
   
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Integer bookId;
	
	private String bookName;
	private Double bookPrice;
}
