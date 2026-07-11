package com.scheduler.distributed_job_scheduler.worker;

import com.scheduler.distributed_job_scheduler.entity.JobEntity;
import com.scheduler.distributed_job_scheduler.repository.JobRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JobWorker {

    private static final Logger logger =
            LoggerFactory.getLogger(JobWorker.class);

    private final JobRepository jobRepository;

    public JobWorker(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public void executeJobs() {

        List<JobEntity> jobs =
                jobRepository.findByStatusOrderByPriorityDesc("QUEUED");

        for (JobEntity job : jobs) {

            try {

                job.setStatus("RUNNING");
                job.setWorkerName("Worker-1");
                jobRepository.save(job);

                logger.info("Executing {}", job.getName());

                Thread.sleep(1000);

                job.setStatus("COMPLETED");
                jobRepository.save(job);

            } catch (Exception e) {

                job.setRetryCount(job.getRetryCount() + 1);

                if (job.getRetryCount() >= 3) {
                    job.setStatus("FAILED");
                } else {
                    job.setStatus("QUEUED");
                }

                jobRepository.save(job);
            }
        }
    }
}