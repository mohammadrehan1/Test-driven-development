package com.example.tdd_demo.controller;

import com.example.tdd_demo.model.Photo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/photos")
public class PhotoController {

    /*@GetMapping
    public String getAllPhotos(){
        return "";
    }*/

    @GetMapping
    public List<Photo> getAllPhotos(){
        List<Photo> photos = new ArrayList<>();
        photos.add(new Photo(1, "java", "www,google.com", "www.google.com"));
        photos.add(new Photo(2, "python", "www,python.com", "www.python.com"));
        photos.add(new Photo(3, "scala", "www,scala.com", "www.scala.com"));

        return photos;
    }
}
