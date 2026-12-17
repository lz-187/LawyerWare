package com.model;

public class DocumentObject {
    private Double id;
    private String title;
    private String content;

    public DocumentObject(){}
    
    public DocumentObject(Double id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }


    public Double getId() {
        return id;
    }
    public void setId(Double id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

}
