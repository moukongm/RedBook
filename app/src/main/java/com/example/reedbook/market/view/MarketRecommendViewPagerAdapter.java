package com.example.reedbook.market.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.reedbook.NoteBookContent.view.NoteBookContentViewPagerAdapter;
import com.example.reedbook.R;

import java.util.List;

public class MarketRecommendViewPagerAdapter extends RecyclerView.Adapter<MarketRecommendViewPagerAdapter.ImageViewHolder> {
    private List<Integer> images;
    private Context context;
    public MarketRecommendViewPagerAdapter(List<Integer> images){
        this.images=images;
    }
    public int getItemCount(){
        if(images!=null){
            return images.size();
        }
        return 0;
    }
    public MarketRecommendViewPagerAdapter.ImageViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        context=parent.getContext();
        View view= LayoutInflater.from(context).inflate(R.layout.market_recommend_head_viewpager,parent,false);
        return new MarketRecommendViewPagerAdapter.ImageViewHolder(view);
    }
    public void onBindViewHolder(MarketRecommendViewPagerAdapter.ImageViewHolder holder, int position){
        Glide.with(context)
                .load(images.get(position))
                .placeholder(holder.imageView.getDrawable())
                .dontAnimate()
                .into(holder.imageView);
    }
    public static class ImageViewHolder extends RecyclerView.ViewHolder{
        ImageView imageView;
        public ImageViewHolder(View view){
            super(view);
            imageView=view.findViewById(R.id.market_recommend_viewpager_picture);
        }
    }
}
