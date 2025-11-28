package com.example.reedbook.NoteBookContent.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.example.reedbook.NoteBookContent.modle.NoteBookContentComment;
import com.example.reedbook.NoteBookContent.modle.NoteBookContentHead;
import com.example.reedbook.R;
import com.example.reedbook.all.view.MainActivity;

import java.util.ArrayList;
import java.util.List;

public class NoteBookContentFragment extends Fragment {
    private List<NoteBookContentComment> commentList=new ArrayList<>();
    private NoteBookContentHead head;
    private ImageView headPicture;
    private ImageView back;
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.notebook_content, container, false);
        RecyclerView recyclerView=view.findViewById(R.id.notebook_content_recycler);
        back=view.findViewById(R.id.notebook_content_back);
        headPicture=view.findViewById(R.id.notebook_content_head);
        Glide.with(getContext())
                .load(R.drawable.toolbar_background)
                .apply(RequestOptions.bitmapTransform(new CircleCrop()))
                .into(headPicture);
        init();
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(getActivity()!=null){
                    getActivity().onBackPressed();
                }
            }
        });
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(getContext());
        recyclerView.setLayoutManager(linearLayoutManager);
        NoteBookContentRecyclerAdapter recyclerAdapter=new NoteBookContentRecyclerAdapter(commentList,head,getContext());
        recyclerView.setAdapter(recyclerAdapter);
        return view;
    }
    private void init(){
        for(int i=0;i<10;i++){
            NoteBookContentComment comment=new NoteBookContentComment(R.drawable.notebook_picture1,"xixi","哈哈哈哈哈哈","昨天","陕西",2);
            commentList.add(comment);
        }
        List<Integer> pictures=new ArrayList<>();
        for(int i=0;i<5;i++){
            pictures.add(R.drawable.toolbar_background);
        }
        head=new NoteBookContentHead("没招了","嘻嘻嘻嘻","#没招了","前天","12:13","陕西",pictures,R.drawable.toolbar_background);
    }
}
