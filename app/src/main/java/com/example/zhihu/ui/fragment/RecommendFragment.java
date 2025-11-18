package com.example.zhihu.ui.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.zhihu.R;
import com.example.zhihu.adapter.QuestionCardAdapter;
import com.example.zhihu.model.QuestionCard;

import java.util.ArrayList;
import java.util.List;

/**
 * 推荐页面Fragment
 * 显示推荐的问答内容列表
 */
public class RecommendFragment extends Fragment {

    private SwipeRefreshLayout swipeRefresh;
    private RecyclerView recyclerView;
    private QuestionCardAdapter adapter;
    private List<QuestionCard> questionList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recommend, container, false);
        
        initViews(view);
        setupRecyclerView();
        setupSwipeRefresh();
        loadData();
        
        return view;
    }

    /**
     * 初始化视图
     */
    private void initViews(View view) {
        swipeRefresh = view.findViewById(R.id.swipe_refresh);
        recyclerView = view.findViewById(R.id.rv_content);
    }

    /**
     * 设置RecyclerView
     */
    private void setupRecyclerView() {
        questionList = new ArrayList<>();
        adapter = new QuestionCardAdapter(getContext(), questionList);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
        
        // 滚动监听 - 用于实现分页加载
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    int totalItemCount = layoutManager.getItemCount();
                    int lastVisibleItem = layoutManager.findLastVisibleItemPosition();
                    
                    // 滚动到倒数第3个item时加载更多
                    if (lastVisibleItem >= totalItemCount - 3) {
                        loadMoreData();
                    }
                }
            }
        });
    }

    /**
     * 设置下拉刷新
     */
    private void setupSwipeRefresh() {
        swipeRefresh.setColorSchemeResources(
                android.R.color.holo_blue_bright,
                android.R.color.holo_green_light,
                android.R.color.holo_orange_light,
                android.R.color.holo_red_light
        );
        
        swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshData();
            }
        });
    }

    /**
     * 加载数据
     */
    private void loadData() {
        // TODO: 从服务器或数据库加载数据
        // 这里使用模拟数据
        questionList.clear();
        questionList.addAll(getMockData());
        adapter.notifyDataSetChanged();
    }

    /**
     * 刷新数据
     */
    private void refreshData() {
        // 模拟网络请求延迟
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                loadData();
                swipeRefresh.setRefreshing(false);
            }
        }, 1500);
    }

    /**
     * 加载更多数据
     */
    private void loadMoreData() {
        // TODO: 实现分页加载
        // 从服务器加载下一页数据
    }

    /**
     * 获取模拟数据
     */
    private List<QuestionCard> getMockData() {
        List<QuestionCard> list = new ArrayList<>();
        
        for (int i = 0; i < 10; i++) {
            QuestionCard card = new QuestionCard();
            card.setUsername("知乎用户" + (i + 1));
            card.setUserBio("互联网从业者");
            card.setQuestion("如何看待某某事件？这是一个值得深入探讨的问题吗？");
            card.setAnswer("这是一个非常好的问题。从多个角度来看，我们可以分析出很多有价值的信息...");
            card.setAgreeCount("1." + i + "k");
            card.setCommentCount(String.valueOf(100 + i * 10));
            list.add(card);
        }
        
        return list;
    }
}
