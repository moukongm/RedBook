package com.example.reedbook.all.view;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.reedbook.R;
import com.example.reedbook.all.SafeStaggeredGridLayoutManager;
import com.example.reedbook.all.modle.NoteBookItem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NoteBookFragment extends Fragment {
    private RecyclerView notebookRecycler;
    private float startX, startY;
    private List<NoteBookItem> notebookItem=new ArrayList<>();
    private MainActivity mainActivity;

    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.notebook_fragment,containeer,false);
        notebookRecycler=view.findViewById(R.id.notebook_recyclerview);
        mainActivity=(MainActivity)getActivity();
        setupTouchHandling();
        SafeStaggeredGridLayoutManager layoutManager=new SafeStaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        layoutManager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_NONE);
        notebookRecycler.setLayoutManager(layoutManager);
        init();
        NoteBookRecyclerAdapter adapter=new NoteBookRecyclerAdapter(notebookItem,getContext(),mainActivity);
        notebookRecycler.setAdapter(adapter);
        notebookRecycler.setNestedScrollingEnabled(false);
        return view;
    }
    private void setupTouchHandling() {
        notebookRecycler.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() {
            @Override
            public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                switch (e.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = e.getX();
                        startY = e.getY();
                        rv.getParent().requestDisallowInterceptTouchEvent(false);
                        break;
                    case MotionEvent.ACTION_MOVE:
                        float endX = e.getX();
                        float endY = e.getY();
                        float dx = Math.abs(endX - startX);
                        float dy = Math.abs(endY - startY);
                        if (dx > dy && dx > 10) {
                            rv.getParent().requestDisallowInterceptTouchEvent(false);
                            return true;
                        }
                        break;
                }
                return false;
            }
        });
    }
    private void init(){
        // 预定义的图片资源
        int[] imageResIds = {
                R.drawable.notebook_picture1,
                R.drawable.toolbar_background,
        };


        for (int i = 0; i < 20; i++) {
            int imageIndex = i % imageResIds.length;
            int imageResId = imageResIds[imageIndex];
            NoteBookItem item = new NoteBookItem(
                    i,
                    "老师，你照镜子看得见自己吗",
                    "暖大师",
                    imageResId,
                    imageIndex==0
            );

            notebookItem.add(item);
        }

    }
    public static NoteBookFragment newInstance(){
        NoteBookFragment fragment=new NoteBookFragment();
        return fragment;
    }
}
