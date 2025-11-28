package com.example.reedbook.mine.view;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.reedbook.R;
import com.example.reedbook.all.modle.NoteBookItem;
import com.example.reedbook.all.view.MainActivity;
import com.example.reedbook.all.view.NoteBookRecyclerAdapter;
import com.example.reedbook.mine.modle.ListItem;

import java.util.ArrayList;
import java.util.List;

public class MineLikeFragment extends Fragment {
    private ViewPager2 viewPager2;
    private List<Integer> list=new ArrayList<>();
    private TextView notebook;
    private TextView video;
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.mine_viewpager_like, containeer, false);
        viewPager2=view.findViewById(R.id.mine_viewpager_like_viewpager);
        list.add(1);
        list.add(2);
        viewPager2.setAdapter(new MineLikeViewPagerAdapter(this,list));
        notebook=view.findViewById(R.id.mine_viewpager_like_notebook);
        video=view.findViewById(R.id.mine_viewpager_like_video);
        setOnClick();
        return view;
    }
    private void setOnClick(){
        notebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewPager2.setCurrentItem(0);
                notebook.setTextColor(Color.BLACK);
                video.setTextColor(Color.parseColor("#8a8a8a"));
            }
        });
        video.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewPager2.setCurrentItem(1);
                notebook.setTextColor(Color.parseColor("#8a8a8a"));
                video.setTextColor(Color.BLACK);
            }
        });
    }
    static public MineLikeFragment newInstance(){
        return new MineLikeFragment();
    }
    static class MineLikeViewPagerAdapter extends FragmentStateAdapter {
        private final List<Integer> dataList;
        public MineLikeViewPagerAdapter(@NonNull FragmentActivity fragmentActivity, List<Integer> dataList) {
            super(fragmentActivity);
            this.dataList = dataList;
        }

        public MineLikeViewPagerAdapter(@NonNull Fragment fragment, List<Integer> dataList) {
            super(fragment);
            this.dataList = dataList;
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            // 获取当前位置的数据
            if(position==0){
                return  MineLikeNoteBookFragment.newInstance();
            }else if (position==1) {
                return MineLikeVideoFragment.newInstance();
            }
            return MineLikeNoteBookFragment.newInstance();
        }

        @Override
        public int getItemCount() {
            return dataList != null ? dataList.size() : 0;
        }

        // 可选：更新数据的方法
        public void updateData(List<Integer> newDataList) {
            this.dataList.clear();
            this.dataList.addAll(newDataList);
            notifyDataSetChanged(); // 通知适配器数据已更改
        }

    }
    public static class MineLikeNoteBookFragment extends Fragment {
        private RecyclerView recyclerView;
        private List<NoteBookItem> list = new ArrayList<>();

        public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.mine_have, containeer, false);
            init();
            recyclerView = view.findViewById(R.id.mine_have_recycler);
            StaggeredGridLayoutManager manager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
            recyclerView.setLayoutManager(manager);
            recyclerView.setAdapter(new NoteBookRecyclerAdapter(list, getContext(), (MainActivity) getActivity()));
            return view;
        }

        private void init() {
            int[] imageResIds = {
                    R.drawable.notebook_picture1,
                    R.drawable.toolbar_background,
                    // 添加更多图片资源...
            };

            // 预计算所有图片的原始尺寸

            for (int i = 0; i < 20; i++) { // 生成20个示例item
                int imageIndex = i % imageResIds.length;
                int imageResId = imageResIds[imageIndex];
                NoteBookItem item = new NoteBookItem(
                        i,
                        "老师，你照镜子看得见自己吗",
                        "暖大师",
                        imageResId,
                        false
                );

                list.add(item);
            }
        }
        public static MineLikeNoteBookFragment newInstance(){
            return new MineLikeNoteBookFragment();
        }
    }
    public static class MineLikeVideoFragment extends Fragment {
        private RecyclerView recyclerView;
        private List<NoteBookItem> list = new ArrayList<>();

        public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState) {
            View view = inflater.inflate(R.layout.mine_have, containeer, false);
            init();
            recyclerView = view.findViewById(R.id.mine_have_recycler);
            StaggeredGridLayoutManager manager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
            recyclerView.setLayoutManager(manager);
            recyclerView.setAdapter(new NoteBookRecyclerAdapter(list, getContext(), (MainActivity) getActivity()));
            return view;
        }

        private void init() {
            int[] imageResIds = {
                    R.drawable.notebook_picture1,
                    R.drawable.toolbar_background,
                    // 添加更多图片资源...
            };

            // 预计算所有图片的原始尺寸

            for (int i = 0; i < 20; i++) { // 生成20个示例item
                int imageIndex = i % imageResIds.length;
                int imageResId = imageResIds[imageIndex];
                NoteBookItem item = new NoteBookItem(
                        i,
                        "老师，你照镜子看得见自己吗",
                        "暖大师",
                        imageResId,
                        true
                );

                list.add(item);
            }
        }
        public static MineLikeVideoFragment newInstance(){
            return new MineLikeVideoFragment();
        }
    }
}
