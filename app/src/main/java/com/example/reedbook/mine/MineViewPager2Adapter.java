package com.example.reedbook.mine;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.reedbook.all.view.MainPageFragment;
import com.example.reedbook.market.view.MarketFragment;
import com.example.reedbook.message.MessageFragment;
import com.example.reedbook.mine.view.MineHouseFragment;
import com.example.reedbook.mine.view.MineLikeFragment;
import com.example.reedbook.mine.view.MineNoteBookFragment;
import com.example.reedbook.mine.view.MinePageFragment;

import java.util.List;

public class MineViewPager2Adapter extends FragmentStateAdapter {
    private final List<Integer> dataList;


    public MineViewPager2Adapter(@NonNull FragmentActivity fragmentActivity, List<Integer> dataList) {
        super(fragmentActivity);
        this.dataList = dataList;
    }

    public MineViewPager2Adapter(@NonNull Fragment fragment, List<Integer> dataList) {
        super(fragment);
        this.dataList = dataList;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // 获取当前位置的数据
        if(position==0){
            return MineNoteBookFragment.newInstance();
        }else if(position==2) {
            return MineLikeFragment.newInstance();
        } else if (position==1) {
            return MineHouseFragment.newInstance();
        }
        return MineNoteBookFragment.newInstance();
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
