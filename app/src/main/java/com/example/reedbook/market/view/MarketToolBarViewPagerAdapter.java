package com.example.reedbook.market.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.reedbook.R;

import java.util.List;

public class MarketToolBarViewPagerAdapter extends RecyclerView.Adapter<MarketToolBarViewPagerAdapter.ViewHolder> {
    private List<String> lists;
    private Context context;
    public MarketToolBarViewPagerAdapter(List<String> lists){
        this.lists=lists;
    }
    public int getItemCount(){
        if(lists!=null){
            return lists.size();
        }
        return 0;
    }
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        context=parent.getContext();
        View view= LayoutInflater.from(context).inflate(R.layout.market_toolbar_viewpager_item,parent,false);
        return new ViewHolder(view);
    }
    public void onBindViewHolder(ViewHolder holder,int position){
       holder.textView.setText(lists.get(position));
    }
    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView textView;
        public ViewHolder(View view){
            super(view);
            textView=view.findViewById(R.id.market_toolbar_viewpager_text);
        }
    }

}
