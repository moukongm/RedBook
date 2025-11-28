package com.example.reedbook.all.view;


import android.graphics.Color;
import android.os.Bundle;

import com.example.reedbook.R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.splashscreen.SplashScreen;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager2.widget.ViewPager2;

import android.view.View;

import android.widget.ImageView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ViewPager2 totalViewPager2;
    private BottomNavigationView bottomNavigationView;
    public static DrawerLayout drawerLayout;

    public void onCreate(Bundle savedInstanceState){
        SplashScreen.installSplashScreen(this);
       super.onCreate(savedInstanceState);
       setContentView(R.layout.activity_main);
        EdgeToEdge.enable(this);
       totalViewPager2=findViewById(R.id.main_viewpager);
       List<Integer> list=new ArrayList<>();
       list.add(1);
       list.add(2);
       list.add(3);
       list.add(4);
       totalViewPager2.setAdapter(new MainPageFragmentAdapter(this,list));
       totalViewPager2.setUserInputEnabled(false);
       ImageView add=(ImageView) findViewById(R.id.bottom_navigation_add);
       add.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               new BottomSheetFragment().show(getSupportFragmentManager(), "tag");

           }
       });
       bottomNavigationView=findViewById(R.id.bottom_navigation);
       addNovigationBadge();
       bottomNavigationView.setOnItemSelectedListener(item ->  {
           int itemId = item.getItemId();
           if (itemId == R.id.bottom_nav_mainpage) {
               totalViewPager2.setCurrentItem(0,false);
           } else if (itemId==R.id.bottom_nav_mine) {
               totalViewPager2.setCurrentItem(3,false);
           } else if (itemId==R.id.bottom_nav_message) {
               totalViewPager2.setCurrentItem(2,false);
           } else if (itemId==R.id.bottom_nav_market) {
               totalViewPager2.setCurrentItem(1,false);
           }
           return true;
       });
       drawerLayout=findViewById(R.id.main);
       drawerLayout.setFitsSystemWindows(false);
    }
   private void addNovigationBadge(){
       BadgeDrawable myBadge = bottomNavigationView.getOrCreateBadge(R.id.bottom_nav_message);
       myBadge.setNumber(6); // 显示数字6
       myBadge.setBackgroundColor(ContextCompat.getColor(this, R.color.red)); // 设置红色背景
       myBadge.setBadgeTextColor(Color.WHITE); // 设置文字颜色为白色
       myBadge.setMaxCharacterCount(3); // 最多显示3个字符（显示99+）
       myBadge.setVerticalOffset(40); // 垂直向下偏移50dp
       myBadge.setHorizontalOffset(5); // 水平向左偏移20dp
       myBadge.setVisible(true);

   }
    public void replaceFragment(Fragment fragment){
        FragmentManager fragmentManager=getSupportFragmentManager();
        FragmentTransaction transaction=fragmentManager.beginTransaction();
        transaction.replace(R.id.notebook_content_fragment_layout,fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}