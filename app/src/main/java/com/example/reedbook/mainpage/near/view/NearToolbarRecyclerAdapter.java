package com.example.reedbook.mainpage.near.view;

import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.reedbook.R;
import com.example.reedbook.mainpage.find.presenter.FindOnItemPageListener;
import com.example.reedbook.mainpage.find.view.ToolbarRecyclerAdapter;

import java.util.ArrayList;
import java.util.List;

public class NearToolbarRecyclerAdapter extends RecyclerView.Adapter<NearToolbarRecyclerAdapter.ViewHolder>{
    private List<String> tool=new ArrayList<>();
    private int selectedposition=0;
    private FindOnItemPageListener listener;
    public NearToolbarRecyclerAdapter(List<String> tool, FindOnItemPageListener listener){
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
    public void onBindViewHolder(NearToolbarRecyclerAdapter.ViewHolder holder, int position){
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
        if (oldPosition != selectedposition) {
            if (oldPosition != -1) {
                notifyItemChanged(oldPosition);
            }
            notifyItemChanged(selectedposition);
        }

    }
    public int getSelectedPosition() {
        return selectedposition;
    }
    public NearToolbarRecyclerAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.find_toolbar_recycler, parent, false);
        NearToolbarRecyclerAdapter.ViewHolder holder = new NearToolbarRecyclerAdapter.ViewHolder(view);
        return holder;
    }
}
