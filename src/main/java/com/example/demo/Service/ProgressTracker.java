package com.example.demo.Service;

import com.example.demo.Model.ThreadProgress;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ProgressTracker {

    private final ConcurrentHashMap<String, ThreadProgress> progressMap = new ConcurrentHashMap<>();

    public void updateProgress(String threadName, int count){

        progressMap.compute(threadName,(key,existing)->{

            if(existing==null){
                return new ThreadProgress(threadName,count);
            }

            existing.setProcessedRecords(existing.getProcessedRecords()+count);
            return existing;

        });
    }

    public Collection<ThreadProgress> getAllProgress(){
        return progressMap.values();
    }

    public void reset(){
        progressMap.clear();
    }
}