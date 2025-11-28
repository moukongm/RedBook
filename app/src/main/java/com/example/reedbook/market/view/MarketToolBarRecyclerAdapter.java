package com.example.reedbook.market.view;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.reedbook.R;
import com.example.reedbook.market.presenter.MarketRecommendOnItemPageListener;

import java.util.List;

public class MarketToolBarRecyclerAdapter extends RecyclerView.Adapter<MarketToolBarRecyclerAdapter.ViewHolder> {
    private List<String> lists;
    private int selectedposition=0;
    private MarketRecommendOnItemPageListener listener;
    public MarketToolBarRecyclerAdapter(List<String> lists,MarketRecommendOnItemPageListener listener){
        this.lists=lists;
        this.listener=listener;
    }
    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView textView;
        public ViewHolder(View view){
            super(view);
            textView=view.findViewById(R.id.market_toolbar_recycler_text);
        }
    }
    public int getItemCount(){
        return lists.size();
    }
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.market_toolbar_recyccler_item,parent,false);
        ViewHolder holder=new ViewHolder(view);
        return holder;
    }
    public void onBindViewHolder(ViewHolder holder,int position){
        holder.textView.setText(lists.get(position));
        if(position==selectedposition){
            holder.textView.setTextSize(20);
            holder.textView.setTypeface(null, Typeface.BOLD);
        }else{
            holder.textView.setTextSize(16);
            holder.textView.setTypeface(null, Typeface.NORMAL);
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
}
