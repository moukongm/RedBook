package com.example.reedbook.mine.view;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.reedbook.R;
import com.example.reedbook.mainpage.find.view.ToolbarRecyclerAdapter;
import com.example.reedbook.mine.modle.ListItem;

import java.util.List;

public class ListRcyclerAdapter extends RecyclerView.Adapter<ListRcyclerAdapter.ViewHolder> {
    private List<ListItem> list;
    private Context context;
    public ListRcyclerAdapter(List<ListItem> list){
        this.list=list;
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, parent, false);
       ViewHolder holder = new ViewHolder(view);
       context=view.getContext();
        return holder;
    }
    public void onBindViewHolder(ViewHolder holder, int position){
        holder.writer.setText(list.get(position).getWriter());
        holder.name.setText(list.get(position).getName());
        holder.image.setImageResource(list.get(position).getImage());
    }
    static class ViewHolder extends RecyclerView.ViewHolder{
        private TextView writer;
        private TextView name;
        private ImageView image;
        public ViewHolder(View view){
            super(view);
            writer=view.findViewById(R.id.list_item_writer);
            name=view.findViewById(R.id.list_item_name);
            image=view.findViewById(R.id.list_item_picture);
        }
    }
}
