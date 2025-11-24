package main.java.com.library.controller;


import java.util.List;

// Class đại diện cho input của người dùng
public class Request {
    private String action;
    private List<String> params;
    private String keyword; // Dùng cho ID/Tiêu đề

    public Request(String action, String keyword, List<String> params) {
        this.action = action;
        this.keyword = keyword;
        this.params = params;
    }

    public String getAction() { return action; }
    public String getKeyword() { return keyword; }
    public List<String> getParams() { return params; }
}