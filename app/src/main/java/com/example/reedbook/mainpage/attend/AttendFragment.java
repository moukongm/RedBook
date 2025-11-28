package com.example.reedbook.mainpage.attend;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.reedbook.R;
import com.example.reedbook.all.view.NoteBookFragment;
import com.example.reedbook.all.view.NoteBookFragmentsAdapter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class AttendFragment extends Fragment {
    private List<Fragment> fragments = new ArrayList<>();
    private ViewPager2 itemviewPager2; // 最内层
    private ViewPager2 middleViewPager2; // 中间层

    private float startX = 0;
    private boolean isHorizontalScroll = false;
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mainpage_attend_fragment, container, false);

        itemviewPager2 = view.findViewById(R.id.mainpage_attend_viewpager);
        findMiddleViewPager();
        fragmentsinit();

        return view;
    }
    private void fragmentsinit() {
        fragments.clear();

        for(int i = 0; i < 1; i++) {
            fragments.add(NoteBookFragment.newInstance());
        }

        NoteBookFragmentsAdapter adapter = new NoteBookFragmentsAdapter(getChildFragmentManager(), getLifecycle());
        adapter.setFragments(fragments);
        itemviewPager2.setAdapter(adapter);

        itemviewPager2.setUserInputEnabled(true);
        itemviewPager2.setOffscreenPageLimit(3);
        setupInnerRecyclerViewTouch();
    }
    private void findMiddleViewPager() {
        // 方法1: 通过父Fragment查找
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && parentFragment.getView() != null) {
            View parentView = parentFragment.getView();
            // 遍历查找中间层 ViewPager2
            middleViewPager2 = findViewPager2InView(parentView);
        }

        // 方法2: 如果没找到，通过Activity查找
        if (middleViewPager2 == null && getActivity() != null) {
            View activityView = getActivity().getWindow().getDecorView();
            middleViewPager2 = findViewPager2InView(activityView);
        }

        Log.d("ViewPager2_Debug", "找到中间层ViewPager2: " + (middleViewPager2 != null));
    }

    private ViewPager2 findViewPager2InView(View view) {
        if (view instanceof ViewPager2 && view != itemviewPager2) {
            return (ViewPager2) view;
        }

        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                ViewPager2 found = findViewPager2InView(viewGroup.getChildAt(i));
                if (found != null && found != itemviewPager2) {
                    return found;
                }
            }
        }
        return null;
    }
    public static AttendFragment newInstance() {
        AttendFragment fragment = new AttendFragment();
        return fragment;
    }
    private void setupInnerRecyclerViewTouch() {
        try {
            // 获取ViewPager2内部的RecyclerView
            Field recyclerViewField = ViewPager2.class.getDeclaredField("mRecyclerView");
            recyclerViewField.setAccessible(true);
            RecyclerView innerRecyclerView = (RecyclerView) recyclerViewField.get(itemviewPager2);

            innerRecyclerView.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() {
                @Override
                public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    switch (e.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            startX = e.getX();
                            // 不允许父View拦截，我们自己处理
                            if (middleViewPager2 != null) {
                                middleViewPager2.setUserInputEnabled(true);
                            }
                            break;
                        case MotionEvent.ACTION_MOVE:
                            if (middleViewPager2 != null) {
                                middleViewPager2.setUserInputEnabled(true);
                            }
                            break;
                    }
                    return false;
                }

                @Override
                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    if (e.getAction() == MotionEvent.ACTION_UP || e.getAction() == MotionEvent.ACTION_CANCEL) {
                        // 触摸结束时重新启用中间层
                        if (middleViewPager2 != null) {
                            middleViewPager2.setUserInputEnabled(true);
                        }
                    }
                }
            });
        } catch (Exception e) {
            Log.e("ViewPager2_Debug", "设置内部RecyclerView触摸失败: " + e.getMessage());
        }
    }
}
