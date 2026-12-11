package com.kenaaann.booklibrary.book;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/books")
public class BookController {

    private ArrayList<Book> books;

    public BookController(){
        this.books = new ArrayList<>();
        this.books.add(new Book("Kenan le Fou", "Kenan", 158, false));
        this.books.add(new Book("Kenan le gagnant", "Kenan", 200, true));
        this.books.add(new Book("Kenan le Perdant", "Kenan", 256, true));
    }

    @GetMapping
    public ArrayList<Book> getBooks(){
        ArrayList<Book> res = new ArrayList<>();
        for(Book b : this.books){
            res.add(b);
        }
        return res;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getABook(@PathVariable int id){
        for(Book b : this.books){
            if(b.getId() == id){
                return new ResponseEntity<>(b, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
