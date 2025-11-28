package com.example.reedbook.all.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager2.widget.ViewPager2;

import com.example.reedbook.R;
import com.example.reedbook.all.SafeStaggeredGridLayoutManager;
import com.example.reedbook.all.modle.VideoItem;

import java.util.ArrayList;
import java.util.List;

public class VideoFragment extends Fragment {
    private ViewPager2 viewPager2;
    private List<VideoItem> lists=new ArrayList<>();
    private VideoViewPagerAdapter adapter;
    private ImageView back;
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.video_fragment,containeer,false);
        init();
        viewPager2=view.findViewById(R.id.video_fragment_viewpager);
        back=view.findViewById(R.id.video_fragment_back);
        adapter=new VideoViewPagerAdapter(this);
        viewPager2.setAdapter(adapter);
        adapter.setFragments(lists);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                pauseAllVideosExcept(position);
                playCurrentVideo(position);
            }

            private void pauseAllVideosExcept(int currentPosition) {
                for (int i = 0; i < adapter.getItemCount(); i++) {
                    if (i != currentPosition) {
                        VideoItemFragment fragment = (VideoItemFragment) adapter.getFragmentAtPosition(i);
                        if (fragment != null) {
                            fragment.pausePlayback();
                        }
                    }
                }
            }

            private void playCurrentVideo(int position) {
                VideoItemFragment currentFragment =(VideoItemFragment) adapter.getFragmentAtPosition(position);
                if (currentFragment != null) {
                    currentFragment.startPlayback();
                }
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(getActivity()!=null){
                    getActivity().onBackPressed();
                }
            }
        });
        return view;
    }
    private void init(){
        VideoItem item=new VideoItem("https://sf1-cdn-tos.huoshanstatic.com/obj/media-fe/xgplayer_doc_video/mp4/xgplayer-demo-360p.mp4");
        for(int i=0;i<20;i++){
            lists.add(item);
        }
    }
}
