package com.bean;

import java.util.List;

public class UserBean {
    private String username; // 用户名
    private String userpassword; // 用户密码
    private List<String> foodlist; // 食物列表（JSON 格式）
    private long likes; // 点赞数
    private String email; // 邮箱

    // Getter 和 Setter 方法
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUserpassword() {
        return userpassword;
    }

    public void setUserpassword(String userpassword) {
        this.userpassword = userpassword;
    }

    public List<String> getFoodlist() {
        return foodlist;
    }

    public void setFoodlist(List<String> foodlist) {
        this.foodlist = foodlist;
    }

    public long getLikes() {
        return likes;
    }

    public void setLikes(long likes) {
        this.likes = likes;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // 重写 toString 方法，方便调试
    @Override
    public String toString() {
        return "UserBean{" +
                "username='" + username + '\'' +
                ", userpassword='" + userpassword + '\'' +
                ", foodlist=" + foodlist +
                ", likes=" + likes +
                ", email='" + email + '\'' +
                '}';
    }
}