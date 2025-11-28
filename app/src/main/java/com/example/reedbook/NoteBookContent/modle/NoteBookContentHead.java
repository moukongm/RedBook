package com.example.reedbook.NoteBookContent.modle;

import android.widget.TextView;

import androidx.constraintlayout.utils.widget.MotionButton;
import androidx.viewpager2.widget.ViewPager2;

import java.util.List;

public class NoteBookContentHead {
    private String  title;
    private String  text;
    private String tag;
    private String day;
    private String time;
    private String local;
    private boolean notLike;
    private List<Integer> pictureSource;
    private  int headpicture;
    public NoteBookContentHead(String title,String text,String tag,String day,String time,String local,List<Integer> pictureSource,int headpicture){
        this.title=title;
        this.text=text;
        this.tag=tag;
        this.day=day;
        this.time=time;
        this.local=local;
        this.notLike=false;
        this.pictureSource=pictureSource;
        this.headpicture=headpicture;
    }

    public int getHeadpicture() {
        return headpicture;
    }

    public String getTime() {
        return time;
    }

    public String getLocal() {
        return local;
    }

    public String getText() {
        return text;
    }

    public boolean isNotLike() {
        return notLike;
    }

    public List<Integer> getPictureSource() {
        return pictureSource;
    }

    public String getDay() {
        return day;
    }

    public String getTag() {
        return tag;
    }

    public String getTitle() {
        return title;
    }

    public void setNotLike(boolean notLike) {
        this.notLike = notLike;
    }
}
