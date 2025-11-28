package com.example.reedbook.NoteBookContent.modle;

public class NoteBookContentComment {
    private int head;
    private String name;
    private String text;
    private String time;
    private String local;
    private int likenum;
    private boolean isLike;
    private boolean isHeat;
    public NoteBookContentComment(int head,String name,String text,String time,String local,int likenum){
        this.head=head;
        this.name=name;
        this.text=text;
        this.local=local;
        this.time=time;
        this.likenum=likenum;
        this.isHeat=false;
        this.isLike=false;
    }

    public int getHead() {
        return head;
    }

    public String getText() {
        return text;
    }

    public String getName() {
        return name;
    }

    public boolean isHeat() {
        return isHeat;
    }

    public int getLikenum() {
        return likenum;
    }

    public boolean isLike() {
        return isLike;
    }

    public String getLocal() {
        return local;
    }

    public String getTime() {
        return time;
    }

    public void setLike(boolean like) {
        isLike = like;
    }

    public void setLikenum(int likenum) {
        this.likenum = likenum;
    }
}
