package com.example.reedbook.all.view;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.reedbook.market.view.MarketFragment;
import com.example.reedbook.message.MessageFragment;
import com.example.reedbook.mine.view.MinePageFragment;

import java.util.List;

public class MainPageFragmentAdapter extends FragmentStateAdapter {
    private final List<Integer> dataList;


    public MainPageFragmentAdapter(@NonNull FragmentActivity fragmentActivity, List<Integer> dataList) {
        super(fragmentActivity);
        this.dataList = dataList;
    }

    public MainPageFragmentAdapter(@NonNull Fragment fragment, List<Integer> dataList) {
        super(fragment);
        this.dataList = dataList;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // 获取当前位置的数据
       if(position==0){
           return MainPageFragment.newInstance();
       }else if(position==2) {
           return MessageFragment.newInstance();
       } else if (position==1) {
           return MarketFragment.newInstance();
       } else if (position==3) {
           return MinePageFragment.newInstance();
       }
        return MainPageFragment.newInstance();
    }

    @Override
    public int getItemCount() {
        return dataList != null ? dataList.size() : 0;
    }

    // 可选：更新数据的方法
    public void updateData(List<Integer> newDataList) {
        this.dataList.clear();
        this.dataList.addAll(newDataList);
        notifyDataSetChanged(); // 通知适配器数据已更改
    }

}
