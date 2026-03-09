package com.example.demo.Service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

@Service
public class DataTransferService {

    private final JdbcTemplate jdbcTemplate;
    private final ExecutorService executorService;
    private final ProgressTracker tracker;

    public DataTransferService(JdbcTemplate jdbcTemplate,
                               ExecutorService executorService,
                               ProgressTracker tracker) {
        this.jdbcTemplate = jdbcTemplate;
        this.executorService = executorService;
        this.tracker = tracker;
    }

    public void transferData(){

        String query="SELECT * FROM source_table";

        List<Map<String,Object>> rows = jdbcTemplate.queryForList(query);

        int batchSize=200;

        for(int i=0;i<rows.size();i+=batchSize){

            int end=Math.min(i+batchSize,rows.size());

            List<Map<String,Object>> batch = rows.subList(i,end);

            executorService.submit(() -> insertBatch(batch));
        }
    }

    private void insertBatch(List<Map<String,Object>> batch){

        String threadName = Thread.currentThread().getName();

        String insertQuery="INSERT INTO destination_table(id,name,salary) VALUES (?,?,?)";

        int count=0;

        for(Map<String,Object> row:batch){

            jdbcTemplate.update(insertQuery,
                    row.get("id"),
                    row.get("name"),
                    row.get("salary"));

            count++;
        }

        tracker.updateProgress(threadName,count);
    }
}