package com.example.reedbook.all.modle;

import com.example.reedbook.R;

public class NoteBookItem {
    private boolean isLike;
    private Integer likeCount;
    private int like;
    private int imageResId;
    private int imageWidth;
    private int imageHeight;
    private int id;
    private String text;
    private String name;
    private int fixedHeight;
    private boolean isVideo;
    public NoteBookItem(){
        this.isLike=false;
        this.likeCount=100;
        this.like= R.drawable.like;
    }
    public NoteBookItem(int id, String text, String name, int imageResId,boolean isVideo) {
        this.id = id;
        this.text = text;
        this.name = name;
        this.imageResId = imageResId;
        this.isLike = false;
        this.likeCount = 100;
        this.isVideo=isVideo;
    }
    public boolean isLike(){
        return isLike;
    }
    public void setLike(boolean like) {
        isLike = like;
    }
    public Integer getLikeCount(){
        return likeCount;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }

    public void setLike(int like) {
        this.like = like;
    }

    public int getLike() {
        return like;
    }


    public int getId() {
        return id;
    }

    public int getImageResId() {
        return imageResId;
    }


    public String getName() {
        return name;
    }

    public String getText() {
        return text;
    }
    public int getCalculatedHeight(int targetWidth) {
        if (imageWidth <= 0 || imageHeight <= 0) {
            return (int) (targetWidth * 1.2); // 默认比例
        }
        float aspectRatio = (float) imageHeight / imageWidth;
        return (int) (targetWidth * aspectRatio);
    }

    public int getFixedHeight() {
        return fixedHeight;
    }

    public void setFixedHeight(int fixedHeight) {
        this.fixedHeight = fixedHeight;
    }

    public boolean isVideo() {
        return isVideo;
    }
}
