package com.example.reedbook.all.view;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.opengl.Visibility;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.NoteBookContent.view.NoteBookContentFragment;
import com.example.reedbook.R;
import com.example.reedbook.all.modle.NoteBookItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NoteBookRecyclerAdapter extends RecyclerView.Adapter<NoteBookRecyclerAdapter.ViewHolder> {
    private List<NoteBookItem> notebookList = new ArrayList<>();
    private Context context;
    private int itemWidth;
    private SparseIntArray imageHeightCache = new SparseIntArray(); // 基于图片资源ID的高度缓存
    private MainActivity mainActivity;

    public NoteBookRecyclerAdapter(List<NoteBookItem> notebookList, Context context,MainActivity mainActivity) {
        this.notebookList = notebookList != null ? notebookList : new ArrayList<>();
        this.context = context;
        this.itemWidth = calculateItemWidth();
        this.mainActivity=mainActivity;

        // 预先计算所有图片的固定高度
        preCalculateHeights();
    }

    private void preCalculateHeights() {
        if (notebookList.isEmpty()) return;

        // 使用图片资源ID作为key，确保同一图片有相同高度
        for (NoteBookItem item : notebookList) {
            int imageResId = item.getImageResId();

            // 如果这个图片的高度还没有计算过，则计算并缓存
            if (imageHeightCache.indexOfKey(imageResId) < 0) {
                // 根据图片资源ID生成确定性的高度（同一图片始终相同高度）
                int height = generateStableHeight(imageResId);
                imageHeightCache.put(imageResId, height);
            }

            // 设置item的固定高度
            item.setFixedHeight(imageHeightCache.get(imageResId));
        }
    }

    private int generateStableHeight(int imageResId) {
         return calculateHeightFromAspectRatio(imageResId);
    }

    private int calculateHeightFromAspectRatio(int imageResId) {
        try {
            // 获取图片的原始尺寸
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(context.getResources(), imageResId, options);

            int originalWidth = options.outWidth;
            int originalHeight = options.outHeight;

            if (originalWidth > 0 && originalHeight > 0) {
                // 根据宽高比计算高度
                return (int) ((float) originalHeight / originalWidth * itemWidth);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 如果计算失败，使用默认高度
        return 400;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        if (position < 0 || position >= notebookList.size()) {
            return;
        }

        NoteBookItem item = notebookList.get(position);

        // 加载头像
        Glide.with(context)
                .load(R.drawable.toolbar_background)
                .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                .into(holder.notebookHeadpicture);

        // 加载内容图片 - 使用基于图片资源ID的固定高度
        loadImageWithFixedHeight(holder, item.getImageResId(), item.getFixedHeight());

        // 设置文本
        holder.notebooktext.setText("老师，你照镜子看得见自己吗");
        holder.notebookName.setText("暖大师");

        // 设置点赞状态
        updateLikeUI(holder, item);

        // 设置点赞点击监听
        final int adapterPosition = position;
        holder.like.setOnClickListener(v -> {
            if (adapterPosition == RecyclerView.NO_POSITION ||
                    adapterPosition >= notebookList.size()) {
                return;
            }

            NoteBookItem currentItem = notebookList.get(adapterPosition);
            toggleLikeState(currentItem, holder);
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(item.isVideo()){
                    mainActivity.replaceFragment(new VideoFragment());
                }else{
                    mainActivity.replaceFragment(new NoteBookContentFragment());
                }
            }
        });
        if(!item.isVideo()){
            holder.layout.setVisibility(View.GONE);
        }
    }

    private void loadImageWithFixedHeight(ViewHolder holder, int imageRes, int fixedHeight) {
        if (holder.notebookpicture == null) return;

        ViewGroup.LayoutParams params = holder.notebookpicture.getLayoutParams();
        if (params == null) {
            params = new ViewGroup.LayoutParams(itemWidth, fixedHeight);
        } else {
            params.width = itemWidth;
            params.height = fixedHeight;
        }
        holder.notebookpicture.setLayoutParams(params);
        Glide.with(holder.itemView.getContext()).clear(holder.notebookpicture);


        Glide.with(context)
                .load(imageRes)
                .override(itemWidth, fixedHeight)
                .centerCrop()
                .into(holder.notebookpicture);
    }

    // 更新数据时重新计算高度
    public void updateData(List<NoteBookItem> newData) {
        this.notebookList = newData != null ? newData : new ArrayList<>();
        this.itemWidth = calculateItemWidth();
        this.imageHeightCache.clear(); // 清空缓存
        preCalculateHeights(); // 重新计算高度
        notifyDataSetChanged();
    }

    // 其他方法保持不变...
    @Override
    public int getItemCount() {
        return notebookList.size();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notebook_recycler_item, parent, false);
        return new ViewHolder(view);
    }

    private void updateLikeUI(ViewHolder holder, NoteBookItem item) {
        if (item.isLike()) {
            holder.like.setImageResource(R.drawable.like_red);
        } else {
            holder.like.setImageResource(R.drawable.like);
        }
        holder.likeNum.setText(String.valueOf(item.getLikeCount()));
    }

    private void toggleLikeState(NoteBookItem item, ViewHolder holder) {
        boolean newLikeState = !item.isLike();
        int likeCountChange = newLikeState ? 1 : -1;

        item.setLike(newLikeState);
        item.setLikeCount(item.getLikeCount() + likeCountChange);

        updateLikeUI(holder, item);
    }

    private int dipToPx(int dip) {
        return (int) (dip * context.getResources().getDisplayMetrics().density);
    }

    private int calculateItemWidth() {
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        return (dm.widthPixels - dipToPx(16)) / 2;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView notebookpicture;
        TextView notebooktext;
        TextView notebookName;
        ImageView notebookHeadpicture;
        ImageView like;
        TextView likeNum;
        LinearLayout layout;

        public ViewHolder(View view) {
            super(view);
            notebookHeadpicture = view.findViewById(R.id.notebook_headpicture);
            notebookpicture = view.findViewById(R.id.notebook_picture);
            notebooktext = view.findViewById(R.id.notebook_text);
            notebookName = view.findViewById(R.id.notebook_name);
            like = view.findViewById(R.id.notebook_like);
            likeNum = view.findViewById(R.id.notebook_likenum);
            layout=view.findViewById(R.id.notebook_player);
        }
    }
}
