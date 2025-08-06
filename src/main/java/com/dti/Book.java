package com.dti;

public class Book {

    private int id;
    private String releaseDate;
    private int pages;
    private String title;

    public Book (String title, String releaseDate, int pages) {
        this.title = title;
        try{
            if(DataValidator.validarData(releaseDate)) this.releaseDate = releaseDate;
            else throw new IllegalArgumentException("THE VALUE "+releaseDate+" IS NOT A VALID DATE");
        }catch (IllegalArgumentException e){
            System.err.println("CANNOT CREATE BOOK, INVALID RELEASE DATE");
            e.printStackTrace();
        }

        this.releaseDate = releaseDate;
        this.pages = pages;
    }
    public Book(){
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public int getPages() {
        return pages;
    }

    public int getId() {
        return id;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id).append(" TITLE: ").append(title).append(" RELEASE DATE: ").append(releaseDate).append(" PAGES: ").append(pages);
        return sb.toString();
    }
}
