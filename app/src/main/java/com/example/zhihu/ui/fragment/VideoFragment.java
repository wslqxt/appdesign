package com.example.zhihu.ui.fragment;

import com.example.zhihu.R;
import com.example.zhihu.adapter.QuestionCardAdapter;
import com.example.zhihu.model.QuestionCard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * 视频页面Fragment
 * 显示视频内容列表
 */
public class VideoFragment extends Fragment {

    private RecyclerView recyclerView;
    private QuestionCardAdapter adapter;
    private List<QuestionCard> videoList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recommend, container, false);
        
        initViews(view);
        setupRecyclerView();
        loadData();
        
        return view;
    }

    private void initViews(View view) {
        recyclerView = view.findViewById(R.id.rv_content);
    }

    private void setupRecyclerView() {
        videoList = new ArrayList<>();
        adapter = new QuestionCardAdapter(getContext(), videoList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    private void loadData() {
        // TODO: 加载视频内容
        videoList.clear();
        adapter.notifyDataSetChanged();
    }
}
