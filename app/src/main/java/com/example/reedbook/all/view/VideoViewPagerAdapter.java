package com.example.reedbook.all.view;

import android.app.Activity;
import android.util.SparseArray;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.adapter.FragmentViewHolder;

import com.example.reedbook.all.modle.VideoItem;

import java.util.ArrayList;
import java.util.List;

public class VideoViewPagerAdapter extends FragmentStateAdapter {
    private List<VideoItem> fragments;
    private SparseArray<VideoItemFragment> itemFragments;
    public VideoViewPagerAdapter(Fragment fragment){
        super(fragment);
        fragments=new ArrayList<>();
        itemFragments=new SparseArray<>();
    }
    public VideoViewPagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }
    public VideoViewPagerAdapter(FragmentActivity fragmentActivity){
        super(fragmentActivity);
        fragments=new ArrayList<>();
    }
    public void setFragments(List<VideoItem> fragmentList) {
        this.fragments = fragmentList;
        notifyDataSetChanged();
    }
    public Fragment createFragment(int position) {
        VideoItemFragment fragment=VideoItemFragment.newInstance(fragments.get(position));
        itemFragments.put(position,fragment);
        return fragment;
    }
    public int getItemCount() {
        return fragments.size();
    }
    public Fragment getFragmentAtPosition(int position) {
        if (position < 0 || position >= getItemCount()) {
            return null;
        }

        // 直接从缓存获取
        VideoItemFragment fragment = itemFragments.get(position);

        // 检查 Fragment 是否还可用
        if (fragment != null && fragment.isAdded() && !fragment.isDetached()) {
            return fragment;
        }

        return null;
    }
}
