package com.example.zhihu.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zhihu.databinding.ItemSettingBinding;
import com.example.zhihu.databinding.ItemSettingHeaderBinding;
import com.example.zhihu.databinding.ItemSettingSwitchBinding;
import com.example.zhihu.model.SettingItem;

import java.util.List;

public class SettingsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private List<SettingItem> items;
    private OnSettingClickListener listener;

    public interface OnSettingClickListener {
        void onSettingClick(SettingItem item);
        void onSwitchChanged(SettingItem item, boolean isChecked);
    }

    public SettingsAdapter(List<SettingItem> items, OnSettingClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).getType().ordinal();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        
        if (viewType == SettingItem.SettingType.HEADER.ordinal()) {
            ItemSettingHeaderBinding binding = ItemSettingHeaderBinding.inflate(inflater, parent, false);
            return new HeaderViewHolder(binding);
        } else if (viewType == SettingItem.SettingType.SWITCH.ordinal()) {
            ItemSettingSwitchBinding binding = ItemSettingSwitchBinding.inflate(inflater, parent, false);
            return new SwitchViewHolder(binding);
        } else {
            ItemSettingBinding binding = ItemSettingBinding.inflate(inflater, parent, false);
            return new NormalViewHolder(binding);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        SettingItem item = items.get(position);

        if (holder instanceof HeaderViewHolder) {
            ((HeaderViewHolder) holder).bind(item);
        } else if (holder instanceof SwitchViewHolder) {
            ((SwitchViewHolder) holder).bind(item, listener);
        } else if (holder instanceof NormalViewHolder) {
            ((NormalViewHolder) holder).bind(item, listener);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        private final ItemSettingHeaderBinding binding;

        HeaderViewHolder(ItemSettingHeaderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(SettingItem item) {
            binding.headerTitle.setText(item.getTitle());
        }
    }

    static class NormalViewHolder extends RecyclerView.ViewHolder {
        private final ItemSettingBinding binding;

        NormalViewHolder(ItemSettingBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(SettingItem item, OnSettingClickListener listener) {
            binding.settingIcon.setImageResource(item.getIconRes());
            binding.settingTitle.setText(item.getTitle());
            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) {
                    listener.onSettingClick(item);
                }
            });
        }
    }

    static class SwitchViewHolder extends RecyclerView.ViewHolder {
        private final ItemSettingSwitchBinding binding;

        SwitchViewHolder(ItemSettingSwitchBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(SettingItem item, OnSettingClickListener listener) {
            binding.settingIconSwitch.setImageResource(item.getIconRes());
            binding.settingTitleSwitch.setText(item.getTitle());
            binding.settingSwitch.setOnCheckedChangeListener(null);
            binding.settingSwitch.setChecked(item.isSwitchState());
            binding.settingSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (listener != null) {
                    listener.onSwitchChanged(item, isChecked);
                }
            });
            binding.getRoot().setOnClickListener(v -> binding.settingSwitch.toggle());
        }
    }
}
