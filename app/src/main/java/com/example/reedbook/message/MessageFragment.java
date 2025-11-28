package com.example.reedbook.message;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.reedbook.R;
import com.example.reedbook.message.view.MessageRecyclerAdapter;

import java.util.ArrayList;
import java.util.List;

public class MessageFragment extends Fragment {
    private RecyclerView messageRecycler;
    List<Integer> messageList=new ArrayList<>();
    private Toolbar toolbar;
    public View onCreateView(LayoutInflater inflater, ViewGroup containeer, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.message_fragment,containeer,false);
        messageRecycler=view.findViewById(R.id.message_recycler);
        toolbar=view.findViewById(R.id.message_toolbar);

        itemInit();
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(getContext());
        messageRecycler.setLayoutManager(linearLayoutManager);
        messageRecycler.setNestedScrollingEnabled(true);
        MessageRecyclerAdapter adapter=new MessageRecyclerAdapter(messageList,getContext());
        messageRecycler.setAdapter(adapter);
        return view;
    }
    public static MessageFragment newInstance(){
        MessageFragment fragment=new MessageFragment();
        return fragment;
    }
    private void itemInit(){
        for(int i=0;i<25;i++){
            messageList.add(1);
        }
    }
}
