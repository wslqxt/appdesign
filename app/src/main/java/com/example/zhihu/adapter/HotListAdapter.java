package com.example.zhihu.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zhihu.R;
import com.example.zhihu.model.HotItem;

import java.util.List;

/**
 * 热榜列表RecyclerView适配器
 */
public class HotListAdapter extends RecyclerView.Adapter<HotListAdapter.ViewHolder> {

    private Context context;
    private List<HotItem> hotList;

    public HotListAdapter(Context context, List<HotItem> hotList) {
        this.context = context;
        this.hotList = hotList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_hot_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HotItem item = hotList.get(position);

        // 设置排名
        holder.tvRank.setText(String.valueOf(item.getRank()));
        
        // 前三名使用特殊颜色
        if (item.getRank() == 1) {
            holder.tvRank.setTextColor(Color.parseColor("#FF6B6B"));
        } else if (item.getRank() == 2) {
            holder.tvRank.setTextColor(Color.parseColor("#FFA07A"));
        } else if (item.getRank() == 3) {
            holder.tvRank.setTextColor(Color.parseColor("#FFB347"));
        } else {
            holder.tvRank.setTextColor(Color.parseColor("#999999"));
        }

        // 设置标题和热度
        holder.tvHotTitle.setText(item.getTitle());
        holder.tvHotCount.setText(item.getHotCount() + " 热度");

        // 设置缩略图
        if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            holder.ivHotImage.setVisibility(View.VISIBLE);
            // TODO: 使用图片加载库加载图片
            // Glide.with(context).load(item.getImageUrl()).into(holder.ivHotImage);
        } else {
            holder.ivHotImage.setVisibility(View.GONE);
        }

        // 点击事件
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 跳转到热榜详情页
            }
        });
    }

    @Override
    public int getItemCount() {
        return hotList != null ? hotList.size() : 0;
    }

    /**
     * ViewHolder
     */
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRank;
        TextView tvHotTitle;
        TextView tvHotCount;
        ImageView ivHotImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            
            tvRank = itemView.findViewById(R.id.tv_rank);
            tvHotTitle = itemView.findViewById(R.id.tv_hot_title);
            tvHotCount = itemView.findViewById(R.id.tv_hot_count);
            ivHotImage = itemView.findViewById(R.id.iv_hot_image);
        }
    }
}
