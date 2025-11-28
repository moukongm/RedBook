package com.example.reedbook.market.view;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.R;
import com.example.reedbook.all.view.MainActivity;
import com.example.reedbook.market.modle.MarketRecommendItem;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.zhpan.bannerview.BannerViewPager;

import java.util.ArrayList;
import java.util.List;


public class GoodsFragment extends Fragment {
    private List<MarketRecommendItem> moregoods = new ArrayList<>();
    private RecyclerView moregoodsrecycler;
    private AppBarLayout appBar;
    private Toolbar toolbar;
    private BannerViewPager<Integer> bannerViewPager;
    private NestedScrollView nestedScrollView;
    private TabLayout tabLayout;
    private List<View> anchorViews;
    private int[] anchorPositions;
    private boolean isScrollingProgrammatically = false;
    private int lastSelectedTab = 0;
    private ImageView storehead;
    private ImageView back;
    private Bundle savedState = new Bundle();
    private static final String STATE_APPBAR = "appbar_state";

    // 添加缺失的标志位
    private boolean isRestoringState = false;
    private boolean isAnchorPositionsCalculated = false;
    private boolean isTabListenerSet = false; // 防止监听器重复设置

    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.market_goods, containeer, false);

        if (savedInstanceState != null) {
            savedState = savedInstanceState;
        }

        // 初始化数据
        goodsInit();

        // 初始化视图
        initViews(view);

        // 设置监听器
        setupAppBarListener();
        setupTabLayout();

         if(savedInstanceState==null){
             view.postDelayed(() -> {
                 calculateAnchorPositions();
                 setupScrollListener();
             }, 200);

         }
        return view;
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.postDelayed(() -> {
            if (savedState.containsKey(STATE_APPBAR)) {
                isRestoringState = true; // 开始状态恢复
                int verticalOffset = savedState.getInt(STATE_APPBAR);
                appBar.setExpanded(verticalOffset == 0, false);
                if (tabLayout != null) {
                    TabLayout.Tab tab = tabLayout.getTabAt(3);
                    if (tab != null) {
                        tab.select();
                        lastSelectedTab = 3;
                    }
                }
                view.postDelayed(() -> {
                    calculateAnchorPositions();
                    isRestoringState = false;
                    Log.d("GoodsFragment", "状态恢复完成");
                }, 200);
            } else {
                isRestoringState = false;
            }
        }, 100);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        CoordinatorLayout.LayoutParams params =
                (CoordinatorLayout.LayoutParams) appBar.getLayoutParams();
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) params.getBehavior();
        if (behavior != null) {
            int verticalOffset = behavior.getTopAndBottomOffset();
            outState.putInt(STATE_APPBAR, verticalOffset);
        }
    }

    @Override
    public void onDestroyView() {
        CoordinatorLayout.LayoutParams params =
                (CoordinatorLayout.LayoutParams) appBar.getLayoutParams();
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) params.getBehavior();
        if (behavior != null) {
            int verticalOffset = behavior.getTopAndBottomOffset();
            savedState.putInt(STATE_APPBAR, verticalOffset);
        }

        // 重置标志位
        isTabListenerSet = false;
        isAnchorPositionsCalculated = false;

        Log.d("destory","true");
        super.onDestroyView();
    }

    private void initViews(View view) {
        // 初始化所有视图
        appBar = view.findViewById(R.id.market_goods_appbar);
        toolbar = view.findViewById(R.id.market_goods_toolbar);
        nestedScrollView = view.findViewById(R.id.market_goods_nestedscroll);
        tabLayout = view.findViewById(R.id.market_goods_tablayout);
        moregoodsrecycler = view.findViewById(R.id.market_goods_more);
        bannerViewPager = view.findViewById(R.id.banner_view);
        storehead=view.findViewById(R.id.market_goods_bottom_shophead);
        back=view.findViewById(R.id.market_goods_back);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(getActivity()!=null){
                    getActivity().onBackPressed();
                }
            }
        });
        Glide.with(getContext())
                .load(R.drawable.toolbar_background)
                .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                .into(storehead);

        // 初始化锚点视图
        anchorViews = new ArrayList<>();
        anchorViews.add(view.findViewById(R.id.anchor_product));
        anchorViews.add(view.findViewById(R.id.anchor_evaluate));
        anchorViews.add(view.findViewById(R.id.anchor_detail));
        anchorViews.add(view.findViewById(R.id.anchor_recommend));

        // 初始化锚点位置数组
        anchorPositions = new int[anchorViews.size()];

        // 设置RecyclerView
        setupRecyclerView();

        // 设置Banner
        setupBanner();
    }

    private void setupRecyclerView() {
        if (moregoodsrecycler == null) return;

        try {
            StaggeredGridLayoutManager manager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
            moregoodsrecycler.setLayoutManager(manager);

            // 关键优化：禁用嵌套滚动
            moregoodsrecycler.setNestedScrollingEnabled(false);

            MarketRecommendRecyclerAdapter adapter = new MarketRecommendRecyclerAdapter(moregoods, getContext(), (MainActivity) getActivity());
            moregoodsrecycler.setAdapter(adapter);
        } catch (Exception e) {
            Log.e("GoodsFragment", "设置RecyclerView时出错", e);
        }
    }

    private void setupBanner() {
        if (bannerViewPager == null) return;

        try {
            List<Integer> list = new ArrayList<>();
            list.add(R.drawable.goods2);
            list.add(R.drawable.goods2);
            bannerViewPager.setAdapter(new BannerViewPagerAdapter()).create(list);
        } catch (Exception e) {
            Log.e("GoodsFragment", "设置Banner时出错", e);
        }
    }

    private void calculateAnchorPositions() {
        if (anchorViews == null || anchorViews.isEmpty() || nestedScrollView == null) {
            Log.e("GoodsFragment", "计算锚点位置时参数为空");
            return;
        }

        try {
            int[] scrollViewLocation = new int[2];
            nestedScrollView.getLocationOnScreen(scrollViewLocation);

            for (int i = 0; i < anchorViews.size(); i++) {
                View anchor = anchorViews.get(i);
                if (anchor == null) continue;

                // 获取锚点在屏幕中的位置
                int anchorTop = anchor.getTop();
                View parent = (View) anchor.getParent();

                // 累加所有父视图的偏移量，直到 NestedScrollView
                while (parent != null && parent != nestedScrollView) {
                    anchorTop += parent.getTop();
                    parent = (View) parent.getParent();
                }

                anchorPositions[i] = anchorTop;

                Log.d("AnchorPosition", "Tab " + i + " 相对位置: " + anchorPositions[i] +
                        ", 视图: " + anchor.getClass().getSimpleName());
            }

            isAnchorPositionsCalculated = true; // 标记锚点位置已计算完成
        } catch (Exception e) {
            Log.e("GoodsFragment", "计算锚点位置时出错", e);
        }
    }

    private void goodsInit() {
        MarketRecommendItem.MarketRecommendGoods goods1 = new MarketRecommendItem.MarketRecommendGoods(R.drawable.goods1, "乌萨奇咖啡杯", "立减7元", 2.9, 6629);
        MarketRecommendItem.MarketRecommendGoods goods2 = new MarketRecommendItem.MarketRecommendGoods(R.drawable.goods2, "猫咪踏雪小斗篷", "限时8.2折 立减7元", 15.9, 2016);
        MarketRecommendItem.MarketRecommendGoods goods3 = new MarketRecommendItem.MarketRecommendGoods(R.drawable.goods3, "小夜灯桌面摆件", "立减7元 退货包邮费", 32, 4610);
        for (int i = 0; i < 4; i++) {
            moregoods.add(goods1);
            moregoods.add(goods2);
            moregoods.add(goods3);
        }
    }

    private void setupTabLayout() {
        if (tabLayout == null) return;

        // 防止监听器重复设置
        if (isTabListenerSet) {
            return;
        }

        tabLayout.clearOnTabSelectedListeners(); // 取消注释，清除旧监听器

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                // 状态恢复期间不处理Tab选择
                if (isRestoringState) {
                    return;
                }

                int position = tab.getPosition();
                if (position == 0) {
                    if (appBar != null) {
                        appBar.setExpanded(true, true);
                    }
                }
                if (!isScrollingProgrammatically) {
                    scrollToTabPosition(tab.getPosition());
                }
                lastSelectedTab = position;
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // 状态恢复期间不处理Tab选择
                if (isRestoringState) {
                    return;
                }

                int position = tab.getPosition();
                if (position == 0) {
                    if (appBar != null) {
                        appBar.setExpanded(true, true);
                    }
                }
                if (!isScrollingProgrammatically) {
                    scrollToTabPosition(tab.getPosition());
                }
            }
        });

        isTabListenerSet = true; // 标记监听器已设置
    }

    private void scrollToTabPosition(int position) {
        // 确保锚点位置已计算完成
        if (!isAnchorPositionsCalculated) {
            Log.w("GoodsFragment", "锚点位置未计算完成，延迟滚动");
            new Handler().postDelayed(() -> scrollToTabPosition(position), 100);
            return;
        }

        if (position < 0 || position >= anchorPositions.length || nestedScrollView == null) {
            return;
        }

        try {
            isScrollingProgrammatically = true;

            // 关键优化：使用预先计算的锚点位置
            int targetScrollY = anchorPositions[position];

            // 计算TabLayout和状态栏的高度
            int tabLayoutHeight = tabLayout != null ? tabLayout.getHeight() : 0;
            int statusBarHeight = getStatusBarHeight();

            // 最终滚动位置 = 锚点位置 - TabLayout高度 - 状态栏高度 + 适当偏移
            int finalScrollY = Math.max(0, targetScrollY - tabLayoutHeight - statusBarHeight + 10);

            nestedScrollView.smoothScrollTo(0, finalScrollY);

            // 延迟重置标志位
            new Handler().postDelayed(() -> isScrollingProgrammatically = false, 300);
        } catch (Exception e) {
            Log.e("GoodsFragment", "滚动到Tab位置时出错", e);
            isScrollingProgrammatically = false;
        }
    }

    private void setupAppBarListener() {
        if (appBar == null || toolbar == null) return;

        appBar.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                if (totalScrollRange == 0) return;

                float collapseRatio = Math.abs(verticalOffset) / (float) totalScrollRange;
                float threshold = 0.3f;

                if (collapseRatio > threshold) {
                    float alpha = (collapseRatio - threshold) / (1 - threshold);
                    toolbar.setAlpha(alpha);
                } else {
                    toolbar.setAlpha(0f);
                }
            }
        });
    }

    private void setupScrollListener() {
        if (nestedScrollView == null) return;

        nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            private int lastScrollY = 0;

            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                // 状态恢复期间不处理滚动
                if (isRestoringState) {
                    return;
                }

                if (!isScrollingProgrammatically) {
                    // 添加滚动方向检测，避免频繁切换
                    boolean isScrollingDown = scrollY > lastScrollY;
                    lastScrollY = scrollY;

                    updateTabOnScroll(scrollY, isScrollingDown);
                }
            }
        });
    }

    private void updateTabOnScroll(int scrollY, boolean isScrollingDown) {
        if (anchorPositions == null || anchorPositions.length == 0 || tabLayout == null) {
            return;
        }

        try {
            int currentTab = findCurrentTab(scrollY, isScrollingDown);
            if (currentTab != -1 && currentTab != lastSelectedTab) {
                TabLayout.Tab tab = tabLayout.getTabAt(currentTab);
                if (tab != null) {
                    isScrollingProgrammatically = true;
                    tab.select();
                    lastSelectedTab = currentTab;
                    new Handler().postDelayed(() -> isScrollingProgrammatically = false, 150);
                }
            }
        } catch (Exception e) {
            Log.e("GoodsFragment", "更新Tab时出错", e);
        }
    }

    private int findCurrentTab(int scrollY, boolean isScrollingDown) {
        if (anchorPositions == null || anchorPositions.length == 0) {
            return 0;
        }

        // 计算TabLayout高度
        int tabLayoutHeight = tabLayout != null ? tabLayout.getHeight() : 0;

        // 有效滚动位置 = 当前滚动位置 + TabLayout高度
        int effectiveScrollY = scrollY + tabLayoutHeight;

        // 添加阈值避免边界抖动
        int threshold = isScrollingDown ? 30 : 60;

        for (int i = anchorPositions.length - 1; i >= 0; i--) {
            if (effectiveScrollY + threshold >= anchorPositions[i]) {
                return i;
            }
        }
        return 0;
    }

    private int getStatusBarHeight() {
        int result = 0;
        int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId > 0) {
            result = getResources().getDimensionPixelSize(resourceId);
        }
        return result;
    }
}