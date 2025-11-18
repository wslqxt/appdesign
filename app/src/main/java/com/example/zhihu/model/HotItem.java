package com.example.zhihu.model;

/**
 * 热榜项数据模型
 */
public class HotItem {
    private int rank;
    private String title;
    private String hotCount;
    private String imageUrl;

    public HotItem() {
    }

    // Getter and Setter methods

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getHotCount() {
        return hotCount;
    }

    public void setHotCount(String hotCount) {
        this.hotCount = hotCount;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
