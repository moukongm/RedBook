package com.example.reedbook.mine.modle;

public class ListItem {
    private String name;
    private String writer;
    private int image;
    public ListItem(String name, String writer, int image){
        this.image=image;
        this.name=name;
        this.writer=writer;
    }

    public String getName() {
        return name;
    }

    public int getImage() {
        return image;
    }

    public String getWriter() {
        return writer;
    }
}
