package com.bookdemo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.bookdemo.DAO.BookRepository;
import com.bookdemo.Model.Book;

@Controller
public class BookController {
    
    @Autowired
    private BookRepository bookRepository;
    
    // Display all books
    @GetMapping("/books")
    public String displayAllBooks(Model model) {
        List<Book> allbooks = bookRepository.findAll();
        model.addAttribute("books", allbooks);
        return "book"; // This should match book.html
    }
    
    // Handle book saving 
    @PostMapping("/books/save")
    public String addBook(@ModelAttribute("book") Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }
    
    @GetMapping("/addBook")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "addBook"; // This should match addBook.html
    }
    
    //update the existing book 
 // Show edit form
    @GetMapping("/books/edit/{id}")
    public String updateBookForm(@PathVariable("id") Long id, Model model) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book ID: " + id));

        model.addAttribute("book", existingBook);
        return "editBook"; // This should match editBook.html
    }

    
    //Step 2: Handle update submission
    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") Book updatedBook) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book ID: " + id));

        // Update fields
        existingBook.setName(updatedBook.getName());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());
        existingBook.setPublicationYear(updatedBook.getPublicationYear());
//        existingBook.setCategory(updatedBook.getCategory());

        bookRepository.save(existingBook); // Save updated data

        return "redirect:/books"; // Go back to list
    }
    
    @GetMapping("/books/delete/{id}")
    public String DeleteBook(@PathVariable("id")Long id,Book book) {
    	bookRepository.deleteById(id);
    	
    	return "redirect:/books";
    }
}