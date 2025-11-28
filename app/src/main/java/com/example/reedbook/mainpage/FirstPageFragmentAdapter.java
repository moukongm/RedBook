package com.example.reedbook.mainpage;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.reedbook.mainpage.attend.AttendFragment;
import com.example.reedbook.mainpage.find.view.FindFragment;
import com.example.reedbook.mainpage.near.view.NearFragment;

import java.util.List;

public class FirstPageFragmentAdapter extends FragmentStateAdapter {
    private final List<Integer> dataList;

    public FirstPageFragmentAdapter(@NonNull FragmentActivity fragmentActivity, List<Integer> dataList) {
        super(fragmentActivity);
        this.dataList = dataList;
    }

    public FirstPageFragmentAdapter(@NonNull Fragment fragment, List<Integer> dataList) {
        super(fragment);
        this.dataList = dataList;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // 获取当前位置的数据
        if(position==0){
            return AttendFragment.newInstance();
        } else if (position==1) {
            return FindFragment.newInstance();
        } else {
            return NearFragment.newInstance();
        }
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
