package com.example.demo.Controller;

import com.example.demo.Model.ThreadProgress;
import com.example.demo.Service.ProgressTracker;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class ProgressController {

    private final ProgressTracker tracker;

    public ProgressController(ProgressTracker tracker) {
        this.tracker = tracker;
    }

    @GetMapping("/progress")
    public Collection<ThreadProgress> getProgress() {

        return tracker.getAllProgress();
    }
}