package com.scheduler.distributed_job_scheduler.service;

import com.scheduler.distributed_job_scheduler.dto.JobDto;
import com.scheduler.distributed_job_scheduler.entity.JobEntity;

import java.util.List;

public interface JobService {
    List<JobDto> getAllJobs();
    JobDto getJobById(Long id);
    JobDto createJob(JobDto jobDto);
    JobDto updateJob(Long id, JobDto jobDto);
    void deleteJob(Long id);
}
