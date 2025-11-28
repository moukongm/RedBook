package com.example.reedbook.all;

import android.util.Log;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

public class SafeStaggeredGridLayoutManager extends StaggeredGridLayoutManager {
    public SafeStaggeredGridLayoutManager(int spanCount, int orientation) {
        super(spanCount, orientation);
    }

    @Override
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(dy, recycler, state);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    public void onScrollStateChanged(int state) {
        try {
            if (getChildCount() == 0 || getItemCount() == 0) {
                return;
            }
            super.onScrollStateChanged(state);
        } catch (IndexOutOfBoundsException e) {
            // 捕获并处理异常，避免崩溃
            Log.e("SafeStaggeredGridLayout", "Scroll state change error: " + e.getMessage());
            // 可以尝试恢复布局
            requestLayout();
        }
    }

    @Override
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            Log.e("SafeStaggeredGridLayout", "Layout children error: " + e.getMessage());
            // 处理布局异常
        }
    }
}
