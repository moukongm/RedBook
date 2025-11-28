package com.example.reedbook.market.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.reedbook.R;
import com.example.reedbook.market.presenter.MarketRecommendOnItemPageListener;

import java.util.ArrayList;
import java.util.List;

public class MarketFragment extends Fragment implements MarketRecommendOnItemPageListener {
    private ViewPager2 toolBarViewPager;
    private RecyclerView toolBar;
    private List<String> toolBarRecyclerText=new ArrayList<>();
    private List<String> toolBarViewPagerText=new ArrayList<>();
    private ViewPager2 pageItems;
    private List<MarketRecommendFragment> fragments=new ArrayList<>();
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState) {
        View view=inflater.inflate(R.layout.market_fragment, containeer, false);
        init();
        toolBarViewPager=view.findViewById(R.id.market_search_viewPager);
        toolBar=view.findViewById(R.id.market_toolbar_text);
        pageItems=view.findViewById(R.id.market_viewpager);
        MarketViewPagerAdapter viewPagerAdapter=new MarketViewPagerAdapter(this);
        viewPagerAdapter.setFragments(fragments);
        pageItems.setAdapter(viewPagerAdapter);
        MarketToolBarCarousel carousel=new MarketToolBarCarousel(getContext(),toolBarViewPagerText,toolBarViewPager);
        carousel.initViews();
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        toolBar.setLayoutManager(linearLayoutManager);
        MarketToolBarRecyclerAdapter recyclerAdapter=new MarketToolBarRecyclerAdapter(toolBarRecyclerText,this);
        toolBar.setAdapter(recyclerAdapter);
        pageItems.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position){
                super.onPageSelected(position);
                recyclerAdapter.setSelectedPosition(position);
                scrollRecyclerViewToPosition(position);
            }
        });

        return view;
    }
    public void init(){
        toolBarRecyclerText.add("推荐");
        toolBarRecyclerText.add("穿搭");
        toolBarRecyclerText.add("潮玩");
        toolBarRecyclerText.add("家居");
        toolBarRecyclerText.add("美护");
        toolBarRecyclerText.add("生鲜");
        toolBarRecyclerText.add("食饮");
        toolBarRecyclerText.add("文玩");
        toolBarViewPagerText.add("编织腰带");
        toolBarViewPagerText.add("电脑");
        toolBarViewPagerText.add("手机");
        for(int i=0;i<8;i++){
            fragments.add(MarketRecommendFragment.newInstance());
        }
    }
    public static MarketFragment newInstance(){
        return new MarketFragment();
    }
    public void onItemClick(int position){
        pageItems.setCurrentItem(position,false);
    }
    public void onPageSelected(int position) {

    }
    private void scrollRecyclerViewToPosition(int position) {
        if (toolBar== null || toolBar.getLayoutManager() == null) {
            return;
        }

        RecyclerView.LayoutManager layoutManager = toolBar.getLayoutManager();
        boolean isVisible = false;
        boolean isFullyVisible = false;

        View targetView = layoutManager.findViewByPosition(position);
        if (targetView != null) {
            int left = targetView.getLeft();
            int right = targetView.getRight();
            int paddingLeft = toolBar.getPaddingLeft();
            int paddingRight = toolBar.getPaddingRight();
            int visibleWidth = toolBar.getWidth() - paddingLeft - paddingRight;
            isFullyVisible = (left >= paddingLeft && right <= visibleWidth + paddingLeft);
            isVisible = true;
        }

        if (!isVisible) {
            toolBar.smoothScrollToPosition(position);
        } else if (!isFullyVisible) {
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                linearLayoutManager.scrollToPositionWithOffset(position,toolBar.getPaddingLeft());
            } else {
                toolBar.smoothScrollToPosition(position);
            }
        }

    }
}
