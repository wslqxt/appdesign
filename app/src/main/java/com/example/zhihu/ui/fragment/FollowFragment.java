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
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * 关注页面Fragment
 * 显示关注用户的动态和回答
 */
public class FollowFragment extends Fragment {

    private SwipeRefreshLayout swipeRefresh;
    private RecyclerView recyclerView;
    private QuestionCardAdapter adapter;
    private List<QuestionCard> followList;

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
        swipeRefresh = view.findViewById(R.id.swipe_refresh);
        recyclerView = view.findViewById(R.id.rv_content);
    }

    private void setupRecyclerView() {
        followList = new ArrayList<>();
        adapter = new QuestionCardAdapter(getContext(), followList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    private void loadData() {
        // TODO: 加载关注用户的内容
        followList.clear();
        adapter.notifyDataSetChanged();
    }
}
