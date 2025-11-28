package com.example.reedbook.all.modle;

public class VideoItem {
    private int head;
    private String write;
    private String text;
    private String videourl;
    public VideoItem(int head,String write,String text,String videourl){
        this.head=head;
        this.write=write;
        this.text=text;
        this.videourl=videourl;
    }
    public VideoItem(String videourl){
        this.videourl=videourl;
    }

    public String getVideourl() {
        return videourl;
    }
}
