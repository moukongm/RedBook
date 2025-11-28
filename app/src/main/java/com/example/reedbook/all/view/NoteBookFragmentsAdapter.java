package com.example.reedbook.all.view;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.ArrayList;
import java.util.List;

public class NoteBookFragmentsAdapter extends FragmentStateAdapter {
    private List<Fragment> fragments;
    public NoteBookFragmentsAdapter(Fragment fragment){
        super(fragment);
        fragments=new ArrayList<>();
    }
    public NoteBookFragmentsAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }
    public NoteBookFragmentsAdapter(FragmentActivity fragmentActivity){
        super(fragmentActivity);
        fragments=new ArrayList<>();
    }
    public void setFragments(List<Fragment> fragmentList) {
        this.fragments = fragmentList;
        notifyDataSetChanged();
    }
    public Fragment createFragment(int position) {

        return fragments.get(position);
    }
    public int getItemCount() {
        return fragments.size();
    }

}
