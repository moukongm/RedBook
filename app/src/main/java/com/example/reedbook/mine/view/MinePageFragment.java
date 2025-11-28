package com.example.reedbook.mine.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.R;
import com.example.reedbook.all.view.MainActivity;
import com.example.reedbook.mine.MineViewPager2Adapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

import jp.wasabeef.glide.transformations.BlurTransformation;

public class MinePageFragment extends Fragment {
    private ImageView background;
    private ImageView headPicture;
    private ImageView menu;
    private DrawerLayout drawerLayout;
    private TabLayout mineTablayout;
    private ViewPager2 mainViewPager;
    private List<Integer> viewpagerList=new ArrayList<>();
    private List<String> titleList;
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mine_fragment_layout, containeer, false);
        background=view.findViewById(R.id.minepage_background);
        headPicture=view.findViewById(R.id.minepage_bar_headpicture);
        mineTablayout=view.findViewById(R.id.mine_tablayout);
        menu=view.findViewById(R.id.minepage_menu);
        mainViewPager=view.findViewById(R.id.mine_viewpager);
        Glide.with(this).load(R.drawable.toolbar_background).apply(RequestOptions.bitmapTransform(new BlurTransformation(3,1))).into(background);
        Glide.with(this).load(R.drawable.toolbar_background).apply(RequestOptions.bitmapTransform(new CircleCrop())).into(headPicture);
        drawerLayout=MainActivity.drawerLayout;
        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
        setAdapter();
        titleList = new ArrayList<>();
        titleList.add("笔记");
        titleList.add("收藏");
        titleList.add("赞过");
        new TabLayoutMediator(mineTablayout, mainViewPager,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                        tab.setText(titleList.get(position));
                    }
                }).attach();
        return view;
    }
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
    }
    public static MinePageFragment newInstance(){
        MinePageFragment fragment=new MinePageFragment();
        return fragment;
    }
    private void setAdapter(){
        viewpagerList.add(1);
        viewpagerList.add(2);
        viewpagerList.add(3);
        mainViewPager.setAdapter(new MineViewPager2Adapter(this,viewpagerList));
    }

}
