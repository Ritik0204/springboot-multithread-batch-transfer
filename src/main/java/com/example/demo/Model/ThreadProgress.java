package com.example.demo.Model;

public class ThreadProgress {

    private String threadName;
    private int processedRecords;

    public ThreadProgress() {
    }

    public ThreadProgress(String threadName, int processedRecords) {
        this.threadName = threadName;
        this.processedRecords = processedRecords;
    }

    public String getThreadName() {
        return threadName;
    }

    public int getProcessedRecords() {
        return processedRecords;
    }

    public void setProcessedRecords(int processedRecords) {
        this.processedRecords = processedRecords;
    }

    @Override
    public String toString() {
        return "ThreadProgress{" +
                "threadName='" + threadName + '\'' +
                ", processedRecords=" + processedRecords +
                '}';
    }
}