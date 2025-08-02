package com.Scheduler.demoScheduler.Service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    @Scheduled(fixedRate = 5000)
    public void cleanFiles() {
        System.out.println("clean Templete :"+System.currentTimeMillis()/1000);

    }
}
