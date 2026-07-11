package com.scheduler.distributed_job_scheduler.scheduler;

import com.scheduler.distributed_job_scheduler.worker.JobWorker;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class JobScheduler {

    private final JobWorker worker;

    public JobScheduler(JobWorker worker) {
        this.worker = worker;
    }

    @Scheduled(fixedRate = 10000)
    public void schedule() {
        worker.executeJobs();
    }
}
