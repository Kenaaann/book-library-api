package com.kenaaann.booklibrary.book;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BookController {

    private Map<Integer, Book> books;
    private int cpt = 1;

    public BookController(){
        this.books = new LinkedHashMap<>();
        this.books.put(this.cpt, new Book("Kenan le Fou", "Kenan", 158, false, this.cpt));
        this.cpt++;
        this.books.put(this.cpt, new Book("Kenan le gagnant", "Kenan", 200, true, this.cpt));
        this.cpt++;
        this.books.put(this.cpt, new Book("Kenan le Perdant", "Kenan", 256, true, this.cpt));
        this.cpt++;
    }

    @GetMapping
    public ArrayList<Book> getBooks(){
        return new ArrayList<>(this.books.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getABook(@PathVariable int id){
        Book book = this.books.get(id);
        if(book != null) {
            return new ResponseEntity<>(book, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> deleteABook(@PathVariable int id){
        if(this.books.remove(id, this.books.get(id))) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Book> createABook(@RequestBody Book book){
        Book newBook = new Book(book.getTitle(), book.getAuthor(), book.getPages(), book.getRead(), this.cpt);
        this.books.put(this.cpt, newBook);
        this.cpt++;
        return new ResponseEntity<>(newBook, HttpStatus.CREATED);
    }

}
