package com.example.zhihu.ui.fragment;

import com.example.zhihu.R;
import com.example.zhihu.adapter.HotListAdapter;
import com.example.zhihu.model.HotItem;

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
 * 热榜页面Fragment
 * 显示热门话题排行榜
 */
public class HotFragment extends Fragment {

    private RecyclerView recyclerView;
    private HotListAdapter adapter;
    private List<HotItem> hotList;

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
        hotList = new ArrayList<>();
        adapter = new HotListAdapter(getContext(), hotList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    private void loadData() {
        // TODO: 加载热榜数据
        hotList.clear();
        hotList.addAll(getMockHotData());
        adapter.notifyDataSetChanged();
    }

    /**
     * 获取模拟热榜数据
     */
    private List<HotItem> getMockHotData() {
        List<HotItem> list = new ArrayList<>();
        
        for (int i = 0; i < 50; i++) {
            HotItem item = new HotItem();
            item.setRank(i + 1);
            item.setTitle("热门话题标题 #" + (i + 1));
            item.setHotCount((500 - i * 5) + "万");
            list.add(item);
        }
        
        return list;
    }
}
