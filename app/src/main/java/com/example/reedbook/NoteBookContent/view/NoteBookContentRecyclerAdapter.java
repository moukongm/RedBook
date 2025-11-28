package com.example.reedbook.NoteBookContent.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.constraintlayout.utils.widget.MotionButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.MyApplication;
import com.example.reedbook.NoteBookContent.Carousel;
import com.example.reedbook.NoteBookContent.modle.NoteBookContentComment;
import com.example.reedbook.NoteBookContent.modle.NoteBookContentHead;
import com.example.reedbook.R;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class NoteBookContentRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;
    private List<NoteBookContentComment> comments;
    private NoteBookContentHead head;
    public Context context;

    public NoteBookContentRecyclerAdapter(List<NoteBookContentComment> comments,NoteBookContentHead head,Context context) {
        this.context=context;
        this.comments=comments;
        this.head=head;
    }
    public int getItemViewType(int position) {
        if (position == 0) {
            return TYPE_HEADER;
        }
        return TYPE_ITEM;
    }
    public int getItemCount(){
        return  comments.size()+1;
    }
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        if(viewType==TYPE_HEADER){
            View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.notebook_content_head,parent,false);
            return new HeaderViewHolder(view);
        }
        View view=LayoutInflater.from(parent.getContext()).inflate(R.layout.notebook_content_comment,parent,false);
        return new ItemViewHolder(view);
    }
    public void onBindViewHolder(RecyclerView.ViewHolder holder,int position){
        if(holder instanceof ItemViewHolder){
            NoteBookContentComment comment=comments.get(position-1);
            ((ItemViewHolder) holder).bind(comment);
        }else if(holder instanceof  HeaderViewHolder){
            ((HeaderViewHolder) holder).bind(head);
        }
    }
    static class HeaderViewHolder extends RecyclerView.ViewHolder{
        TextView title;
        TextView text;
        TextView tag;
        TextView day;
        TextView time;
        TextView local;
        MaterialButton notLike;
        ViewPager2 viewPager2;
        LinearLayout layout;
        ImageView smallHead;
        HeaderViewHolder(View view){
            super(view);
            title=view.findViewById(R.id.notebook_content_title);
            text=view.findViewById(R.id.notebook_content_text);
            tag=view.findViewById(R.id.notebook_content_tag);
            day=view.findViewById(R.id.notebook_content_day);
            time=view.findViewById(R.id.notebook_content_time);
            local=view.findViewById(R.id.notebook_content_local);
            notLike=view.findViewById(R.id.notebook_content_notlike);
            viewPager2=view.findViewById(R.id.notebook_content_picture);
            layout=view.findViewById(R.id.notebook_content_indicator);
            smallHead=view.findViewById(R.id.notebook_content_smallhead);
        }
        void bind(NoteBookContentHead head){
            title.setText(head.getTitle());
            text.setText(head.getText());
            tag.setText(head.getTag());
            day.setText(head.getDay());
            time.setText(head.getTime());
            local.setText(head.getLocal());

            Carousel carousel=new Carousel(MyApplication.getContext(),layout,viewPager2);
            carousel.initViews(head.getPictureSource());
            Glide.with(MyApplication.getContext())
                    .load(head.getHeadpicture())
                    .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                    .into(smallHead);
        }
    }
    static class ItemViewHolder extends RecyclerView.ViewHolder{
        ImageView head;
        TextView name;
        TextView text;
        TextView time;
        TextView local;
        ImageView like;
        TextView likenum;
        ImageView notlike;
        ItemViewHolder(View view){
            super(view);
            head=view.findViewById(R.id.notebook_content_comment_head);
            name=view.findViewById(R.id.notebook_content_comment_name);
            text=view.findViewById(R.id.notebook_content_comment_text);
            time=view.findViewById(R.id.notebook_content_comment_time);
            local=view.findViewById(R.id.notebook_content_comment_local);
            like=view.findViewById(R.id.notebook_content_comment_like);
            likenum=view.findViewById(R.id.notebook_content_comment_likenum);
            notlike=view.findViewById(R.id.notebook_content_comment_notlike);
        }
        void bind(NoteBookContentComment comment){
            Glide.with(MyApplication.getContext())
                    .load(comment.getHead())
                    .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                    .into(head);
            name.setText(comment.getText());
            text.setText(comment.getText());
            time.setText(comment.getTime());
            local.setText(comment.getLocal());
            like.setImageResource(R.drawable.like);
            likenum.setText(String.valueOf(comment.getLikenum()));
            like.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(comment.isLike()){
                        like.setImageResource(R.drawable.like);
                        comment.setLike(false);
                        comment.setLikenum(comment.getLikenum()-1);
                        likenum.setText(String.valueOf(comment.getLikenum()));
                    }else{
                        like.setImageResource(R.drawable.like_red);
                        comment.setLike(true);
                        comment.setLikenum(comment.getLikenum()+1);
                        likenum.setText(String.valueOf(comment.getLikenum()));
                    }
                }
            });

        }
    }

}
