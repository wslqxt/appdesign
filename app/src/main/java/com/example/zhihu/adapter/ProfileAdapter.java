package com.example.zhihu.adapter;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;


import com.example.zhihu.R;
import com.example.zhihu.model.ProfileItem;


import java.util.List;
public class ProfileAdapter extends BaseAdapter {
    private Context context;
    private List<ProfileItem> items;
    private LayoutInflater inflater;

    public ProfileAdapter(Context context, List<ProfileItem> items) {
        this.context = context;
        this.items = items;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return items != null ? items.size() : 0;
    }

    @Override
    public ProfileItem getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item_profile, parent, false);
            holder = new ViewHolder();
            holder.iconContainer = convertView.findViewById(R.id.icon_container);
            holder.ivIcon = convertView.findViewById(R.id.iv_item_icon);
            holder.tvTitle = convertView.findViewById(R.id.tv_item_title);
            holder.tvValue = convertView.findViewById(R.id.tv_item_value);
            holder.ivArrow = convertView.findViewById(R.id.iv_arrow);
            convertView.setTag(holder);
            convertView.setBackgroundColor(Color.parseColor("#40FFFFFF")); // 25%白色
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        ProfileItem item = items.get(position);

        // 设置图标
        holder.ivIcon.setImageResource(item.getIconResId());

        // 设置标题
        holder.tvTitle.setText(item.getTitle());

        // 设置值，如果为空显示提示文本
        if (item.getValue() == null || item.getValue().isEmpty()) {
            holder.tvValue.setText("未设置");
            holder.tvValue.setTextColor(context.getResources().getColor(android.R.color.darker_gray));
        } else {
            holder.tvValue.setText(item.getValue());
            holder.tvValue.setTextColor(context.getResources().getColor(R.color.text_secondary));
        }

        return convertView;
    }

    /**
     * ViewHolder模式优化性能
     */
    static class ViewHolder {
        View iconContainer;
        ImageView ivIcon;
        TextView tvTitle;
        TextView tvValue;
        ImageView ivArrow;
    }

    /**
     * 更新指定位置的数据
     */
    public void updateItem(int position, String newValue) {
        if (position >= 0 && position < items.size()) {
            items.get(position).setValue(newValue);
            notifyDataSetChanged();
        }
    }

    /**
     * 批量更新数据
     */
    public void updateData(List<ProfileItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }
}
