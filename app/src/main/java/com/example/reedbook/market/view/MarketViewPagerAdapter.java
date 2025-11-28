package com.example.reedbook.market.view;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public class MarketViewPagerAdapter extends FragmentStateAdapter {
    private List<? extends Fragment> fragments;
    public MarketViewPagerAdapter(Fragment fragment){
        super(fragment);
        fragments=new ArrayList<>();
    }
    public MarketViewPagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }
    public MarketViewPagerAdapter(FragmentActivity fragmentActivity){
        super(fragmentActivity);
        fragments=new ArrayList<>();
    }
    public void setFragments(List<? extends Fragment> fragments) {
        this.fragments = fragments;
        notifyDataSetChanged();
    }
    public Fragment createFragment(int position) {

        return fragments.get(position);
    }
    public int getItemCount() {
        return fragments.size();
    }

}
