package com.example.reedbook.mainpage.find.view;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.reedbook.R;
import com.example.reedbook.all.view.NoteBookFragment;
import com.example.reedbook.all.view.NoteBookFragmentsAdapter;
import com.example.reedbook.mainpage.find.presenter.FindOnItemPageListener;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/*public class FindFragment extends Fragment {
    private List<String> tool = new ArrayList<>();
    private List<Fragment> fragments = new ArrayList<>();
    private ViewPager2 itemviewPager2;
    private ViewPager2 outviewPager2;

    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mainpage_find_fragment_layout, containeer, false);
        ToolInit();
        RecyclerView toolbar = view.findViewById(R.id.find_toolbar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        toolbar.setLayoutManager(linearLayoutManager);
        linearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        ToolbarRecyclerAdapter adapter = new ToolbarRecyclerAdapter(tool);
        toolbar.setAdapter(adapter);
        itemviewPager2 = view.findViewById(R.id.mainpage_viewpager);
        outviewPager2 = getParentFragment().getView().findViewById(R.id.main_viewpager);
        fragmentsinit();
        return view;
    }

    public static FindFragment newInstance() {
        FindFragment fragment = new FindFragment();
        return fragment;
    }

    private void ToolInit() {
        tool.add("推荐");
        tool.add("视频");
        tool.add("直播");
        tool.add("短剧");
        tool.add("游戏");
        tool.add("手工");
        tool.add("美食");
    }

    private void fragmentsinit() {
        for (int i = 0; i < 7; i++) {
            fragments.add(NoteBookFragment.newInstance());
        }
        NoteBookFragmentsAdapter viewPageradapter = new NoteBookFragmentsAdapter(this);
        viewPageradapter.setFragments(fragments);
        itemviewPager2.setAdapter(viewPageradapter);
        itemviewPager2.setCurrentItem(3);
        itemviewPager2.setUserInputEnabled(true);
        itemviewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateOuterViewPagerScroll();
            }
        });
        // 重置所有设置
        itemviewPager2.setUserInputEnabled(true);
        itemviewPager2.setOffscreenPageLimit(3); // 增加离屏页面限制
        itemviewPager2.setCurrentItem(3,false);

        // 禁用嵌套滚动
        itemviewPager2.setNestedScrollingEnabled(false);

        // 添加详细的调试信息
        Log.d("ViewPager2_Debug","=== ViewPager2 状态 ===");
        Log.d("ViewPager2_Debug","UserInputEnabled: "+itemviewPager2.isUserInputEnabled());
        Log.d("ViewPager2_Debug","Adapter count: "+(itemviewPager2.getAdapter()!=null?itemviewPager2.getAdapter().

                getItemCount() :"null"));
        Log.d("ViewPager2_Debug","Current item: "+itemviewPager2.getCurrentItem());

        itemviewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback()

        {
            @Override
            public void onPageScrolled ( int position, float positionOffset, int positionOffsetPixels){
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                Log.d("ViewPager2_Debug", "Page scrolled: " + position + ", offset: " + positionOffset);
            }

            @Override
            public void onPageSelected ( int position){
                super.onPageSelected(position);
                Log.d("ViewPager2_Debug", "Page selected: " + position);
                updateOuterViewPagerScroll();
            }

            @Override
            public void onPageScrollStateChanged ( int state){
                super.onPageScrollStateChanged(state);
                String stateStr = "Unknown";
                switch (state) {
                    case ViewPager2.SCROLL_STATE_IDLE:
                        stateStr = "IDLE";
                        break;
                    case ViewPager2.SCROLL_STATE_DRAGGING:
                        stateStr = "DRAGGING";
                        break;
                    case ViewPager2.SCROLL_STATE_SETTLING:
                        stateStr = "SETTLING";
                        break;
                }
                Log.d("ViewPager2_Debug", "Scroll state: " + stateStr);
            }
        });

        // 添加触摸监听器来调试触摸事件
        itemviewPager2.setOnTouchListener(new View.OnTouchListener()

        {
            @Override
            public boolean onTouch (View v, MotionEvent event){
                Log.d("ViewPager2_Debug", "ViewPager2 touch event: " + MotionEvent.actionToString(event.getAction()));
                return false; // 不消费事件，继续传递
            }
        });
    }
    private void updateOuterViewPagerScroll() {
        if (outviewPager2 == null) return;

        int currentPosition = itemviewPager2.getCurrentItem();
        int itemCount = itemviewPager2.getAdapter().getItemCount();

        // 当内部ViewPager2在第一个或最后一个页面时，允许外部滑动
        // 否则禁用外部滑动
        if (currentPosition == 0 || currentPosition == itemCount - 1) {
            outviewPager2.setUserInputEnabled(true);
        } else {
            outviewPager2.setUserInputEnabled(false);
        }
    }
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 检查是否在外部 ViewPager2 中
        checkIfInOuterViewPager();

        // 确保 ViewPager2 有正确的高度
        ensureViewPagerHeight();
    }

    private void checkIfInOuterViewPager() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            Log.d("ViewPager2_Debug", "Parent fragment: " + parentFragment.getClass().getSimpleName());
        }

        // 如果我们在外部 ViewPager2 中，需要特殊处理
        if (getParentFragment() != null && getParentFragment().getView() != null) {
            View parentView = getParentFragment().getView();
            ViewPager2 outerPager = parentView.findViewById(R.id.main_viewpager); // 替换为您的实际ID
            if (outerPager != null) {
                Log.d("ViewPager2_Debug", "Found outer ViewPager2, setting up nested scrolling");
                setupNestedScrollingWithOuterPager(outerPager);
            }
        } else {
            // 如果没有父 Fragment，尝试从 Activity 中查找
            Activity activity = getActivity();
            if (activity != null) {
                ViewPager2 outerPager = activity.findViewById(R.id.main_viewpager); // 替换为您的实际ID
                if (outerPager != null) {
                    Log.d("ViewPager2_Debug", "Found outer ViewPager2 in Activity, setting up nested scrolling");
                    setupNestedScrollingWithOuterPager(outerPager);
                }
            }
        }
    }

    private void ensureViewPagerHeight() {
        itemviewPager2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                itemviewPager2.getViewTreeObserver().removeOnGlobalLayoutListener(this);

                if (itemviewPager2.getHeight() < 500) { // 如果高度太小
                    Log.d("ViewPager2_Debug", "ViewPager2 height too small: " + itemviewPager2.getHeight() + ", requesting layout");

                    // 强制重新布局
                    ViewGroup.LayoutParams params = itemviewPager2.getLayoutParams();
                    params.height = ViewGroup.LayoutParams.MATCH_PARENT;
                    itemviewPager2.setLayoutParams(params);
                    itemviewPager2.requestLayout();
                }
            }
        });
    }
    private void setupNestedScrollingWithOuterPager(ViewPager2 outerPager) {
        this.outviewPager2 = outerPager;

        // 设置内部 ViewPager2 的触摸处理
        itemviewPager2.setOnTouchListener(new View.OnTouchListener() {
            private float startX = 0;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = event.getX();
                        // 暂时禁用外部 ViewPager2 的滑动
                        if (outviewPager2 != null) {
                            outviewPager2.setUserInputEnabled(false);
                        }
                        break;

                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        // 重新启用外部 ViewPager2 的滑动
                        if (outviewPager2 != null) {
                            outviewPager2.setUserInputEnabled(true);
                        }
                        break;
                }
                return false;
            }
        });

        // 更新原有的 updateOuterViewPagerScroll 方法
        itemviewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateOuterViewPagerScroll();
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                if (state == ViewPager2.SCROLL_STATE_IDLE && outviewPager2 != null) {
                    outviewPager2.setUserInputEnabled(true);
                }
            }
        });
    }
}*/
public class FindFragment extends Fragment implements FindOnItemPageListener {
    private List<String> tool = new ArrayList<>();
    private List<Fragment> fragments = new ArrayList<>();
    private ViewPager2 itemviewPager2; // 最内层
    private ViewPager2 middleViewPager2; // 中间层

    private float startX = 0;
    private boolean isHorizontalScroll = false;
    private RecyclerView toolbar;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.mainpage_find_fragment_layout, container, false);

        ToolInit();

         toolbar = view.findViewById(R.id.find_toolbar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        toolbar.setLayoutManager(linearLayoutManager);

        ToolbarRecyclerAdapter adapter = new ToolbarRecyclerAdapter(tool,this);
        toolbar.setAdapter(adapter);

        itemviewPager2 = view.findViewById(R.id.mainpage_viewpager);

        // 查找中间层 ViewPager2
        findMiddleViewPager();

        fragmentsinit();

        itemviewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
          public void onPageSelected(int position){
                super.onPageSelected(position);
                adapter.setSelectedPosition(position);
                scrollRecyclerViewToPosition(position);
            }
        });

        return view;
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

    private void fragmentsinit() {
        fragments.clear();

        for(int i = 0; i < tool.size(); i++) {
            fragments.add(NoteBookFragment.newInstance());
        }

        NoteBookFragmentsAdapter adapter = new NoteBookFragmentsAdapter(getChildFragmentManager(), getLifecycle());
        adapter.setFragments(fragments);
        itemviewPager2.setAdapter(adapter);

        itemviewPager2.setUserInputEnabled(true);
        itemviewPager2.setOffscreenPageLimit(3);

        // 关键：设置触摸事件处理
        setupDirectTouchHandling();

        Log.d("ViewPager2_Debug", "内层ViewPager2初始化完成");
    }

    private void setupDirectTouchHandling() {
        // 方法1: 直接为itemviewPager2设置触摸监听
        itemviewPager2.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                Log.d("ViewPager2_Touch", "内层触摸: " + MotionEvent.actionToString(event.getAction()));
                return handleDirectTouchEvent(event);
            }
        });

        // 方法2: 为内部RecyclerView设置触摸拦截
        setupInnerRecyclerViewTouch();

        // 方法3: 确保中间层在适当时候被禁用
        itemviewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                Log.d("ViewPager2_State", "内层滑动状态: " + state);
                if (state == ViewPager2.SCROLL_STATE_DRAGGING && middleViewPager2 != null) {
                    middleViewPager2.setUserInputEnabled(false);
                }
            }
        });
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
                                middleViewPager2.setUserInputEnabled(false);
                            }
                            break;
                        case MotionEvent.ACTION_MOVE:
                            float currentX = e.getX();
                            float dx = Math.abs(currentX - startX);
                            // 如果是横向滑动，保持中间层禁用
                            if (dx > 5) {
                                if(itemviewPager2.getCurrentItem()==0&&(currentX-startX)>0){
                                    middleViewPager2.setUserInputEnabled(true);
                                } else if (itemviewPager2.getCurrentItem()==6&&(currentX-startX)<0) {
                                    middleViewPager2.setUserInputEnabled(true);
                                }else if (middleViewPager2 != null) {
                                    middleViewPager2.setUserInputEnabled(false);
                                }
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

    private boolean handleDirectTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                startX = event.getX();
                isHorizontalScroll = false;
                // 立即禁用中间层
                if (middleViewPager2 != null) {
                    middleViewPager2.setUserInputEnabled(false);
                }
                Log.d("ViewPager2_Touch", "ACTION_DOWN - 禁用中间层");
                break;

            case MotionEvent.ACTION_MOVE:
                if (!isHorizontalScroll) {
                    float currentX = event.getX();
                    float dx = Math.abs(currentX - startX);
                    // 检测到横向滑动，保持中间层禁用
                    if (dx > 15) {
                        isHorizontalScroll = true;
                        Log.d("ViewPager2_Touch", "检测到横向滑动 - 保持中间层禁用");
                    }
                }
                break;

            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                // 延迟一点时间再启用中间层，避免立即启用导致冲突
                if (middleViewPager2 != null) {
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            middleViewPager2.setUserInputEnabled(true);
                            Log.d("ViewPager2_Touch", "延迟启用中间层");
                        }
                    }, 100);
                }
                isHorizontalScroll = false;
                Log.d("ViewPager2_Touch", "ACTION_UP - 准备启用中间层");
                break;
        }

        return false;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // 确保在Fragment销毁时启用中间层
        if (middleViewPager2 != null) {
            middleViewPager2.setUserInputEnabled(true);
        }
    }

    // ... 其他方法
    private void ToolInit() {
        tool.add("推荐");
        tool.add("视频");
        tool.add("直播");
        tool.add("短剧");
        tool.add("游戏");
        tool.add("手工");
        tool.add("美食");
    }
    public static FindFragment newInstance() {
        FindFragment fragment = new FindFragment();
        return fragment;
    }
    public void onItemClick(int position){
        itemviewPager2.setCurrentItem(position,false);
    }
    public void onPageSelected(int position) {

    }
    private void scrollRecyclerViewToPosition(int position) {
        if (toolbar== null || toolbar.getLayoutManager() == null) {
            return;
        }

        RecyclerView.LayoutManager layoutManager = toolbar.getLayoutManager();

        // 检查目标位置是否在可见范围内
        boolean isVisible = false;
        boolean isFullyVisible = false;

        View targetView = layoutManager.findViewByPosition(position);
        if (targetView != null) {
            int left = targetView.getLeft();
            int right = targetView.getRight();
            int paddingLeft = toolbar.getPaddingLeft();
            int paddingRight = toolbar.getPaddingRight();
            int visibleWidth = toolbar.getWidth() - paddingLeft - paddingRight;

            // 检查是否完全可见
            isFullyVisible = (left >= paddingLeft && right <= visibleWidth + paddingLeft);
            isVisible = true;
        }

        if (!isVisible) {
            // 完全不可见，滚动到该位置
            toolbar.smoothScrollToPosition(position);
        } else if (!isFullyVisible) {
            // 部分可见，使其完全可见
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                linearLayoutManager.scrollToPositionWithOffset(position,toolbar.getPaddingLeft());
            } else {
                toolbar.smoothScrollToPosition(position);
            }
        }

    }
}