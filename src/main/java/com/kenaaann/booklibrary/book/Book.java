package com.kenaaann.booklibrary.book;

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
}
