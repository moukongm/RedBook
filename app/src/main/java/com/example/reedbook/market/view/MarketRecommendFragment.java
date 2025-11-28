package com.example.reedbook.market.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.reedbook.R;
import com.example.reedbook.all.SafeStaggeredGridLayoutManager;
import com.example.reedbook.all.view.MainActivity;
import com.example.reedbook.market.modle.MarketRecommendItem;

import java.util.ArrayList;
import java.util.List;

public class MarketRecommendFragment extends Fragment {
    private List<MarketRecommendItem> items=new ArrayList<>();
    private List<Integer> headPictures=new ArrayList<>();
    private RecyclerView recyclerView;
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.market_recommend_layout,containeer,false);
        recyclerView=view.findViewById(R.id.market_recommend_recycler);
        SafeStaggeredGridLayoutManager layoutManager=new SafeStaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        layoutManager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_NONE);
        recyclerView.setLayoutManager(layoutManager);
        init();
        MarketRecommendRecyclerAdapter adapter=new  MarketRecommendRecyclerAdapter(items,getContext(),(MainActivity) getActivity());
        recyclerView.setAdapter(adapter);
        recyclerView.setNestedScrollingEnabled(false);
        return view;
    }
    private void init(){
        headPictures.add(R.drawable.goods1);
        headPictures.add(R.drawable.goods2);
        headPictures.add(R.drawable.goods3);
        MarketRecommendItem.MarketRecommendHead head=new MarketRecommendItem.MarketRecommendHead(headPictures);
        MarketRecommendItem.MarketRecommendGoods goods1=new MarketRecommendItem.MarketRecommendGoods(R.drawable.goods1,"乌萨奇咖啡杯","立减7元",2.9,6629);
        MarketRecommendItem.MarketRecommendGoods goods2=new MarketRecommendItem.MarketRecommendGoods(R.drawable.goods2,"猫咪踏雪小斗篷","限时8.2折 立减7元",15.9,2016);
        MarketRecommendItem.MarketRecommendGoods goods3=new MarketRecommendItem.MarketRecommendGoods(R.drawable.goods3,"小夜灯桌面摆件","立减7元 退货包邮费",32,4610);
        items.add(head);
        for(int i=0;i<4;i++){
            items.add(goods1);
            items.add(goods2);
            items.add(goods3);
        }
    }
    public static MarketRecommendFragment newInstance(){
        return new MarketRecommendFragment();
    }

}
