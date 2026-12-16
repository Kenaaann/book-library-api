package com.kenaaann.booklibrary.book;

import java.util.Objects;

public class Book {
    private String title;
    private String author;
    private int pages;
    private boolean read;

    private int id;

    public Book(String name, String author, int pages, boolean read, int cpt){
        this.title = name;
        this.author = author;
        this.pages = pages;
        this.read = read;
        this.id = cpt;
    }

    public Book(String name, String author, int pages, int cpt){
        this(name, author, pages, false, cpt);
    }

    public Book(){
        this(null,null,0, false, 0);
    }

    public String getTitle() {
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }

    public int getPages(){
        return this.pages;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id) { this.id = id;}

    public boolean getRead(){
        return this.read;
    }

    @Override
    public String toString(){
        String res = this.id + " | " + this.title + " by " +this.author + " has " + this.pages + " pages. ";
        if(getRead()){
            res += "Finished.";
        } else {
            res += "Not finished.";
        }
        return res;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return getPages() == book.getPages() && getRead() == book.getRead() && getId() == book.getId() && Objects.equals(getTitle(), book.getTitle()) && Objects.equals(getAuthor(), book.getAuthor());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitle(), getAuthor(), getPages(), getRead(), getId());
    }
}
