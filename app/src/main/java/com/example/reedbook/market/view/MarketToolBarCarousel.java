package com.example.reedbook.market.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class MarketToolBarCarousel {
    private Context mContext;
    private List<String> originalTexts=new ArrayList<>();
    private ViewPager2 viewPager2;
    private android.os.Handler handler;
    //设置是否自动播放
    private boolean AUTO_SCROLL=false;
    private long Banner_Time=2000;
    public MarketToolBarCarousel(Context mContext,List<String> originalTexts,ViewPager2 viewPager2){
        this.mContext=mContext;
        this.originalTexts=originalTexts;
        this.viewPager2=viewPager2;
        handler=new Handler(Looper.getMainLooper());
    }
    public void initViews(){
        originalTexts.add(0,originalTexts.get(originalTexts.size()-1));
        originalTexts.add(originalTexts.get(1));
        MarketToolBarViewPagerAdapter adapter=new MarketToolBarViewPagerAdapter(originalTexts);
        viewPager2.setAdapter(adapter);
        viewPager2.setCurrentItem(1,true);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position){
                if(position==originalTexts.size()-1){
                    viewPager2.setCurrentItem(1,true);
                } else if (position==0) {
                    viewPager2.setCurrentItem(originalTexts.size()-2,true);
                }
            }
        });
        startAutoScrool();
    }
    public void startAutoScrool(){
        handler.removeCallbacks(autoScrollRunnable);//移除之前的回调，防止多次启用
        handler.postDelayed(autoScrollRunnable,Banner_Time);
        AUTO_SCROLL=true;
    }
    //在Runnable中处理自动滚动
    private final Runnable autoScrollRunnable=new Runnable() {
        @Override
        public void run() {
            int current=viewPager2.getCurrentItem();
            if(current==originalTexts.size()-2){
                viewPager2.setCurrentItem(1,false);
            } else{
                viewPager2.setCurrentItem(current+1,false);
            }
            handler.postDelayed(this,Banner_Time);
        }
    };
    public void stopAutoScrool(){
        handler.removeCallbacks(autoScrollRunnable);
        AUTO_SCROLL=false;
    }
}

