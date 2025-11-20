package com.bookdemo.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookdemo.Model.Book;

public interface BookRepository extends JpaRepository<Book, Long>{

}
