package com.example.reedbook.NoteBookContent.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.reedbook.R;

import java.util.List;

public class NoteBookContentViewPagerAdapter extends RecyclerView.Adapter<NoteBookContentViewPagerAdapter.ImageViewHolder>{
    private List<Integer> images;
    private Context context;
    public NoteBookContentViewPagerAdapter(List<Integer> images){
        this.images=images;
    }
    public int getItemCount(){
        if(images!=null){
            return images.size();
        }
        return 0;
    }
    public ImageViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        context=parent.getContext();
        View view= LayoutInflater.from(context).inflate(R.layout.notebook_content_viewpager,parent,false);
        return new ImageViewHolder(view);
    }
    public void onBindViewHolder(ImageViewHolder holder,int position){
        Glide.with(context).load(images.get(position)).into(holder.imageView);
    }
    public static class ImageViewHolder extends RecyclerView.ViewHolder{
        ImageView imageView;
        public ImageViewHolder(View view){
            super(view);
            imageView=view.findViewById(R.id.notebook_content_comment_picture);
        }
    }

}
