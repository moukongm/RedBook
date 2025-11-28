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

public class MineHouseFragment extends Fragment {
    private ViewPager2 viewPager2;
    private List<Integer> list=new ArrayList<>();
    private TextView notebookText;
    private TextView alubmText;
    private TextView listText;
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.mine_viewpager_house, containeer, false);
        viewPager2=view.findViewById(R.id.mine_viewpager_house_viewpager);
        list.add(1);
        list.add(2);
        list.add(3);
        viewPager2.setAdapter(new MineHouseViewPagerAdapter(this,list));
        notebookText=view.findViewById(R.id.mine_viewpager_house_notebook);
        alubmText=view.findViewById(R.id.mine_viewpager_house_album);
        listText=view.findViewById(R.id.mine_viewpager_house_list);
        setOnClick();
        return view;
    }
    private void setOnClick(){
        notebookText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewPager2.setCurrentItem(0);
                listText.setTextColor(Color.parseColor("#8a8a8a"));
                alubmText.setTextColor(Color.parseColor("#8a8a8a"));
                notebookText.setTextColor(Color.BLACK);
            }
        });
        alubmText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewPager2.setCurrentItem(1);
                listText.setTextColor(Color.parseColor("#8a8a8a"));
                notebookText.setTextColor(Color.parseColor("#8a8a8a"));
                alubmText.setTextColor(Color.BLACK);
            }
        });
        listText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewPager2.setCurrentItem(2);
                notebookText.setTextColor(Color.parseColor("#8a8a8a"));
                alubmText.setTextColor(Color.parseColor("#8a8a8a"));
                listText.setTextColor(Color.BLACK);
            }
        });
    }
    static public MineHouseFragment newInstance(){
        return new MineHouseFragment();
    }
    static class MineHouseViewPagerAdapter extends FragmentStateAdapter {
        private final List<Integer> dataList;
        public MineHouseViewPagerAdapter(@NonNull FragmentActivity fragmentActivity, List<Integer> dataList) {
            super(fragmentActivity);
            this.dataList = dataList;
        }

        public MineHouseViewPagerAdapter(@NonNull Fragment fragment, List<Integer> dataList) {
            super(fragment);
            this.dataList = dataList;
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            // 获取当前位置的数据
            if(position==0){
                return  MineHouseNoteBookFragment.newInstance();
            }else if(position==2) {
                return  MineHouseListFragment.newInstance();
            } else if (position==1) {
                return MineHouseAlbumFragment.newInstance();
            }
            return MineHouseNoteBookFragment.newInstance();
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
    public static class MineHouseNoteBookFragment extends Fragment {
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
                        imageIndex==0
                );

                list.add(item);
            }
        }
        public static MineHouseNoteBookFragment newInstance(){
            return new MineHouseNoteBookFragment();
        }
    }
    public static class MineHouseAlbumFragment extends Fragment {
        public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
            View view = inflater.inflate(R.layout.album_empty, containeer, false);
            return view;
        }
        public static MineHouseAlbumFragment newInstance(){
            return new MineHouseAlbumFragment();
        }

    }
    public static class MineHouseListFragment extends Fragment {
        private RecyclerView recyclerView;
        private List<ListItem> list=new ArrayList<>();
        public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
            View view = inflater.inflate(R.layout.mine_have, containeer, false);
            init();
            recyclerView=view.findViewById(R.id.mine_have_recycler);
            LinearLayoutManager manager=new LinearLayoutManager(getContext());
            recyclerView.setLayoutManager(manager);
            recyclerView.setAdapter(new ListRcyclerAdapter(list));
            return view;
        }
        private void init(){
            int[] imageResIds = {
                    R.drawable.notebook_picture1,
                    R.drawable.toolbar_background,
            };
            for (int i = 0; i < 40; i++) { // 生成20个示例item
                int imageIndex = i % imageResIds.length;
                int imageResId = imageResIds[imageIndex];
                ListItem item = new ListItem(
                        "开饭了",
                        "由 @今天吃了么 创建",
                        imageResId
                );

                list.add(item);
            }
        }
        public static MineHouseListFragment newInstance(){
            return new MineHouseListFragment();
        }
    }
}
