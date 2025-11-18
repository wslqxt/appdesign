package com.example.zhihu.adapter;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zhihu.R;
import com.example.zhihu.model.QuestionCard;

import java.util.List;

/**
 * 问答卡片RecyclerView适配器
 */
public class QuestionCardAdapter extends RecyclerView.Adapter<QuestionCardAdapter.ViewHolder> {

    private Context context;
    private List<QuestionCard> questionList;

    public QuestionCardAdapter(Context context, List<QuestionCard> questionList) {
        this.context = context;
        this.questionList = questionList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_question_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        QuestionCard card = questionList.get(position);

        // 设置用户信息
        holder.tvUsername.setText(card.getUsername());
        holder.tvUserBio.setText(card.getUserBio());
        
        // 设置问题和回答
        holder.tvQuestion.setText(card.getQuestion());
        holder.tvAnswer.setText(card.getAnswer());
        
        // 设置互动数据
        holder.tvAgreeCount.setText(card.getAgreeCount() + " 赞同");
        holder.tvCommentCount.setText(card.getCommentCount() + " 评论");
        
        // 设置回答配图可见性
        if (TextUtils.isEmpty(card.getImageUrl())) {
            holder.ivAnswerImage.setVisibility(View.GONE);
        } else {
            holder.ivAnswerImage.setVisibility(View.VISIBLE);
            // TODO: 使用图片加载库加载图片
            // Glide.with(context).load(card.getImageUrl()).into(holder.ivAnswerImage);
        }

        // 关注按钮点击事件
        holder.tvFollow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                card.setFollowed(!card.isFollowed());
                holder.tvFollow.setText(card.isFollowed() ? "已关注" : "关注");
            }
        });

        // 赞同点击事件
        holder.llAgree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                card.setAgreed(!card.isAgreed());
                // TODO: 更新UI和发送网络请求
            }
        });

        // 评论点击事件
        holder.llComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 跳转到评论页面
            }
        });

        // 收藏点击事件
        holder.ivCollect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                card.setCollected(!card.isCollected());
                // TODO: 更新UI和发送网络请求
            }
        });

        // 分享点击事件
        holder.ivShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 打开分享对话框
            }
        });

        // 展开全文点击事件
        holder.tvExpand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 跳转到问题详情页
                // Intent intent = new Intent(context, QuestionDetailActivity.class);
                // context.startActivity(intent);
            }
        });

        // 整个卡片点击事件
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 跳转到问题详情页
                // Intent intent = new Intent(context, QuestionDetailActivity.class);
                // context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return questionList != null ? questionList.size() : 0;
    }

    /**
     * ViewHolder
     */
    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAvatar;
        TextView tvUsername;
        TextView tvUserBio;
        TextView tvFollow;
        TextView tvQuestion;
        TextView tvAnswer;
        ImageView ivAnswerImage;
        TextView tvExpand;
        LinearLayout llAgree;
        TextView tvAgreeCount;
        LinearLayout llComment;
        TextView tvCommentCount;
        ImageView ivCollect;
        ImageView ivShare;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            
            ivAvatar = itemView.findViewById(R.id.iv_avatar);
            tvUsername = itemView.findViewById(R.id.tv_username);
            tvUserBio = itemView.findViewById(R.id.tv_user_bio);
            tvFollow = itemView.findViewById(R.id.tv_follow);
            tvQuestion = itemView.findViewById(R.id.tv_question);
            tvAnswer = itemView.findViewById(R.id.tv_answer);
            ivAnswerImage = itemView.findViewById(R.id.iv_answer_image);
            tvExpand = itemView.findViewById(R.id.tv_expand);
            llAgree = itemView.findViewById(R.id.ll_agree);
            tvAgreeCount = itemView.findViewById(R.id.tv_agree_count);
            llComment = itemView.findViewById(R.id.ll_comment);
            tvCommentCount = itemView.findViewById(R.id.tv_comment_count);
            ivCollect = itemView.findViewById(R.id.iv_collect);
            ivShare = itemView.findViewById(R.id.iv_share);
        }
    }
}
