package com.javaTraining.firstApplication.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaTraining.firstApplication.Repositories.StoriesRepository;
import com.javaTraining.firstApplication.models.Stories;

@Service
public class StoryService {
	@Autowired
	StoriesRepository x;
	public List<Stories> getAllstories(){
		return x.findAll();
	}
	public Stories getOneStory(int id) {
		return x.getById(id);
	}
	public Stories createstory(Stories Storyfromreq) {
		return x.save(Storyfromreq);
	}
	public String deleteStory(int id) {
		x.deleteById(id);
		return "Story deleted sucessfully";
	}
	
	
}
