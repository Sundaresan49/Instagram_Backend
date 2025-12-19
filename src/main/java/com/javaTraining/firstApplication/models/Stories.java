package com.javaTraining.firstApplication.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
public class Stories {
	@Id
	private int id;
	private String storiesData;
	private int likes;
public Stories() {}
public Stories(int id,String storiesData,int likes) {
	this.id=id;
	this.storiesData=storiesData;
	this.likes=likes;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getStoriesData() {
	return storiesData;
}
public void setStoriesData(String storiesData) {
	this.storiesData = storiesData;
}
public int getLikes() {
	return likes;
}
public void setLikes(int likes) {
	this.likes = likes;
}
	
}
