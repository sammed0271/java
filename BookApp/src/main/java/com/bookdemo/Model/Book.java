package com.bookdemo.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String author;
    private Double price;
    private Integer publicationYear;
//    private String category; 
//    @ManyToOne
//    @JoinColumn(name = "publisher_id")
//    private Publisher publisher;
    
//    private String category;
    
    // Constructors
    public Book() {}
    
    public Book(String name, String author, Double price, Integer publicationYear, String category) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.publicationYear = publicationYear;
//        this.category = category;
        
        //this.publisher = publisher;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    
    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }
    
//    public String getCategory() { return category; }
//    public void setCategory(String category) { this.category = category; }
}