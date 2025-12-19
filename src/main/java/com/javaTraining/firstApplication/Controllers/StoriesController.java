package com.javaTraining.firstApplication.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaTraining.firstApplication.Service.StoryService;
import com.javaTraining.firstApplication.models.Stories;

@RestController
@RequestMapping("/stories")   // localhost:8080/stories
public class StoriesController {

    @Autowired
    private StoryService storyService;

    @GetMapping("/get")
    public List<Stories> getAllStories() {
        return storyService.getAllstories();
    }
    @GetMapping("/get/{id}")
    public Stories getSingleStory(@PathVariable int id) {
        return storyService.getOneStory(id);
    }


    @PostMapping("/create")
    public Stories createStory(@RequestBody Stories story) {
        return storyService.createstory(story);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteStory(@PathVariable int id) {
        return storyService.deleteStory(id);
    }
}
