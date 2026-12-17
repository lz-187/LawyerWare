package com.model;

public class Note {
    private Double id;
    private String title;
    private String text;
    private double caseId;

    public Note(){}

    public Note(Double id, String title, String text, Double caseId) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.caseId = caseId;
    }


    public Double getId() {
        return id;
    }
    public void setId(Double id) {
        this.id = id;
    }
    public Double getCaseId(){
        return caseId;
    }
    public void setCaseId(Double caseId){
        this.caseId = caseId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
}
