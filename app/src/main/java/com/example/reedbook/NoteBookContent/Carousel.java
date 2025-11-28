package com.example.reedbook.NoteBookContent;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.viewpager2.widget.ViewPager2;

import com.example.reedbook.NoteBookContent.view.NoteBookContentViewPagerAdapter;
import com.example.reedbook.R;

import java.util.ArrayList;
import java.util.List;

public class Carousel {
    private Context mContext;
    private LinearLayout dotLinearLayout;
    private List<ImageView> mImageList=new ArrayList<>();
    private List<Integer> originalImages=new ArrayList<>();
    private ViewPager2 viewPager2;
    public Carousel(Context mContext, LinearLayout dotLinearLayout, ViewPager2 viewPager2){
        this.mContext=mContext;
        this.dotLinearLayout=dotLinearLayout;
        this.viewPager2=viewPager2;
    }
    public void initViews(List<Integer> resourse){
        for(int id:resourse){
            originalImages.add(id);
            ImageView dotImageView=new ImageView(mContext);
            if(originalImages.size()==1){
                dotImageView.setImageResource(R.drawable.red_dot);
            }else {
                dotImageView.setImageResource(R.drawable.grey_dot);
            }
            LinearLayout.LayoutParams dotImageLayoutParams=new LinearLayout.LayoutParams(30,30);
            dotImageLayoutParams.setMargins(2,0,2,0);
            //设置 dotImageView的布局参数
            dotImageView.setLayoutParams(dotImageLayoutParams);
            mImageList.add(dotImageView);
            //将视图动态添加到布局容器
            dotLinearLayout.addView(dotImageView);
        }
        //设置适配器
        NoteBookContentViewPagerAdapter adapter=new NoteBookContentViewPagerAdapter(originalImages);
        viewPager2.setAdapter(adapter);
        viewPager2.setCurrentItem(0,false);
        //设置ViewPager2的页面更改监听器，处理标志点和边界情况
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position){
                for(int i=0;i<mImageList.size();i++){
                    if(i==position){
                        mImageList.get(i).setImageResource(R.drawable.red_dot);
                    }else{
                        mImageList.get(i).setImageResource(R.drawable.grey_dot);
                    }
                }
            }
        });
    }
}
