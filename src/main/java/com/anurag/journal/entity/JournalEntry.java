package com.anurag.journal.entity;

public class JournalEntry {
    private long id;

    private String title;

    private String content;

    public long getID(){
        return id;
    }
    public void setID(long ID){
        this.id =ID;
    }

    public String getTitle(){
        return title;
    }
    public void setTitle(String TITLE){
        this.title=TITLE;
    }

    public String getContent(){
        return content;
    }
    public void setContent(String CONTENT){

        this.content=CONTENT;
    }

}
