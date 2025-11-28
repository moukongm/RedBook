package com.example.reedbook.all.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.R;
import com.example.reedbook.all.modle.VideoItem;

public class VideoItemFragment extends Fragment {
    private VideoItem videoItem;
    private PlayerView playerView;
    private ExoPlayer exoPlayer;
    private ImageView head;
    private boolean isFragmentVisible = false;
    public VideoItemFragment(VideoItem videoItem){
        this.videoItem=videoItem;
    }
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.video_item,containeer,false);
        exoPlayer=new ExoPlayer.Builder(getContext()).build();
        playerView=view.findViewById(R.id.video_item_playerview);
        head=view.findViewById(R.id.video_item_head);
        Glide.with(getContext())
                .load(R.drawable.toolbar_background)
                .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                .into(head);
        playerView.setPlayer(exoPlayer);
        setPlayer();
        return view;
    }
    private void setPlayer(){
        MediaItem mediaItem = MediaItem.fromUri(videoItem.getVideourl());
        exoPlayer.setMediaItem(mediaItem);
        exoPlayer.setRepeatMode(ExoPlayer.REPEAT_MODE_ALL);
        exoPlayer.prepare();
        exoPlayer.setPlayWhenReady(false);
    }
    static VideoItemFragment newInstance(VideoItem videoItem){
        return new VideoItemFragment(videoItem);
    }
    public void startPlayback() {
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    public void pausePlayback() {
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        // 释放播放器资源
        if (exoPlayer != null) {
            exoPlayer.release();
            exoPlayer = null;
        }
    }
}
