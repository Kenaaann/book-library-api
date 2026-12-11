package com.kenaaann.booklibrary.book;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> deleteABook(@PathVariable int id){
        for(Book b: this.books){
            if(b.getId() == id){
                this.books.remove(b);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
