package com.example.reedbook.all.view;

import static android.view.ViewConfiguration.getTouchSlop;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.reedbook.R;
import com.example.reedbook.mainpage.FirstPageFragmentAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class MainPageFragment extends Fragment {
    private ViewPager2 findViewPager2;
    private TabLayout tabLayout;
    private ImageView menu;
    private DrawerLayout drawerLayout;

    private TextView near;
    private TextView find;
    private TextView attend;
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mainpage_fragment_layout, containeer, false);
        findViewPager2=view.findViewById(R.id.main_page_viewpager);
        near=view.findViewById(R.id.toolbar_local);
        find=view.findViewById(R.id.toolbar_find);
        attend=view.findViewById(R.id.toolbar_attend);
        List<Integer> data=new ArrayList<>();
        data.add(1);
        data.add(1);
        data.add(1);
        FirstPageFragmentAdapter adapter=new FirstPageFragmentAdapter(this,data);
        findViewPager2.setAdapter(adapter);
        findViewPager2.setUserInputEnabled(true);
        findViewPager2.setCurrentItem(1,false);
        tabLayout=view.findViewById(R.id.mainpage_tablayout);
        new TabLayoutMediator(tabLayout,findViewPager2,((tab, position) -> {})).attach();
        menu=view.findViewById(R.id.mainpage_menu);
        drawerLayout=MainActivity.drawerLayout;
        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
        near.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewPager2.setCurrentItem(2);
                near.setTextColor(Color.BLACK);
                find.setTextColor(Color.parseColor("#CDCDCD"));
                attend.setTextColor(Color.parseColor("#CDCDCD"));
            }
        });
        find.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewPager2.setCurrentItem(1);
                find.setTextColor(Color.BLACK);
                near.setTextColor(Color.parseColor("#CDCDCD"));
                attend.setTextColor(Color.parseColor("#CDCDCD"));
            }
        });
        attend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                findViewPager2.setCurrentItem(0);
                attend.setTextColor(Color.BLACK);
                near.setTextColor(Color.parseColor("#CDCDCD"));
                find.setTextColor(Color.parseColor("#CDCDCD"));
            }
        });
        findViewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if(position==1){
                    find.setTextColor(Color.BLACK);
                    near.setTextColor(Color.parseColor("#CDCDCD"));
                    attend.setTextColor(Color.parseColor("#CDCDCD"));
                } else if (position==2) {
                    near.setTextColor(Color.BLACK);
                    find.setTextColor(Color.parseColor("#CDCDCD"));
                    attend.setTextColor(Color.parseColor("#CDCDCD"));
                }else{
                    attend.setTextColor(Color.BLACK);
                    near.setTextColor(Color.parseColor("#CDCDCD"));
                    find.setTextColor(Color.parseColor("#CDCDCD"));
                }
            }
        });
        return view;
    }
    public static MainPageFragment newInstance(){
        MainPageFragment fragment=new MainPageFragment();
        return fragment;
    }

}
