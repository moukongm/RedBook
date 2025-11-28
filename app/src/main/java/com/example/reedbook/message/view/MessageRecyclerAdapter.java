package com.example.reedbook.message.view;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.R;
import com.example.reedbook.mainpage.find.view.ToolbarRecyclerAdapter;

import java.util.List;

public class MessageRecyclerAdapter extends RecyclerView.Adapter<MessageRecyclerAdapter.ViewHolder> {
    private List<Integer> mList;
    private Context context;
    public MessageRecyclerAdapter(List<Integer> mList, Context context){
        this.mList=mList;
        this.context=context;
    }
    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView name;
        ImageView head;
        TextView text;
        TextView day;
        public ViewHolder(View view){
            super(view);
            name=view.findViewById(R.id.message_name);
            head=view.findViewById(R.id.message_head);
            text=view.findViewById(R.id.message_text);
            day=view.findViewById(R.id.message_day);
        }
    }
    public int getItemCount(){
        return mList.size();
    }
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.message_item,parent,false);
        ViewHolder holder=new ViewHolder(view);
        return holder;
    }
    public void onBindViewHolder(ViewHolder holder, int position){
       holder.name.setText("番茄大王");
       holder.text.setText("好的");
       holder.day.setText("10-22");
       Glide.with(context).load(R.drawable.notebook_picture1).apply(RequestOptions.bitmapTransform(new CircleCrop())).into(holder.head);
    }
}
