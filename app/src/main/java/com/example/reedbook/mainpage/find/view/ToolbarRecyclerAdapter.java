package com.example.reedbook.mainpage.find.view;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.reedbook.R;
import com.example.reedbook.mainpage.find.presenter.FindOnItemPageListener;

import java.util.ArrayList;
import java.util.List;

public class ToolbarRecyclerAdapter extends RecyclerView.Adapter<ToolbarRecyclerAdapter.ViewHolder> {
    private List<String> tool=new ArrayList<>();
    private int selectedposition=0;
    private FindOnItemPageListener listener;
    public ToolbarRecyclerAdapter(List<String> tool, FindOnItemPageListener listener){
        this.tool=tool;
        this.listener=listener;
    }
    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView textView;
        public ViewHolder(View view){
            super(view);
            textView=view.findViewById(R.id.find_tool_recycler);
        }
    }
    public int getItemCount(){
        return tool.size();
    }
    public void onBindViewHolder(ViewHolder holder,int position){
        holder.textView.setText(tool.get(position));
        if(position==selectedposition){
            holder.textView.setTextColor(Color.BLACK);
        }else {
            holder.textView.setTextColor(Color.parseColor("#CDCDCD"));
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               if(listener!=null){
                   listener.onItemClick(position);
               }
                setSelectedPosition(position);
            }
        });
    }
    public void setSelectedPosition(int position) {
        int oldPosition = selectedposition;
        selectedposition = position;

        // 局部刷新，提高性能
        if (oldPosition != -1) {
            notifyItemChanged(oldPosition);
        }
        if (selectedposition != -1) {
            notifyItemChanged(selectedposition);
        }
    }
    public int getSelectedPosition() {
        return selectedposition;
    }
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.find_toolbar_recycler, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

}
