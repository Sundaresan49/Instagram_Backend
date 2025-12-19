package com.javaTraining.firstApplication.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.javaTraining.firstApplication.models.Stories;


public interface StoriesRepository extends JpaRepository<Stories,Integer> {

}
