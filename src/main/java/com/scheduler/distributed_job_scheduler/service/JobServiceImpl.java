package com.scheduler.distributed_job_scheduler.service;

import com.scheduler.distributed_job_scheduler.dto.JobDto;
import com.scheduler.distributed_job_scheduler.entity.JobEntity;
import com.scheduler.distributed_job_scheduler.exception.JobNotFoundException;
import com.scheduler.distributed_job_scheduler.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public List<JobDto> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public JobDto getJobById(Long id) {
        return jobRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new JobNotFoundException("Job not found with id: " + id));
    }

    @Override
    public JobDto createJob(JobDto jobDto) {

        JobEntity entity = new JobEntity();

        entity.setName(jobDto.getName());
        entity.setCronExpression(jobDto.getSchedule());

        entity.setStatus(jobDto.getStatus());
        entity.setRetryCount(jobDto.getRetryCount());
        entity.setPriority(jobDto.getPriority());
        entity.setQueueName(jobDto.getQueueName());
        entity.setWorkerName(jobDto.getWorkerName());

        return toDto(jobRepository.save(entity));
   }

   @Override
   public JobDto updateJob(Long id, JobDto jobDto) {

        JobEntity entity = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException("Job not found with id: " + id));

        entity.setName(jobDto.getName());
        entity.setCronExpression(jobDto.getSchedule());
        entity.setStatus(jobDto.getStatus());
        entity.setRetryCount(jobDto.getRetryCount());
        entity.setPriority(jobDto.getPriority());
        entity.setQueueName(jobDto.getQueueName());
        entity.setWorkerName(jobDto.getWorkerName());

        return toDto(jobRepository.save(entity));
   }

    @Override
    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new JobNotFoundException("Job not found with id: " + id);
        }
        jobRepository.deleteById(id);
    }

    private JobDto toDto(JobEntity entity) {
        JobDto dto = new JobDto();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setSchedule(entity.getCronExpression());

        dto.setStatus(entity.getStatus());
        dto.setRetryCount(entity.getRetryCount());
        dto.setPriority(entity.getPriority());
        dto.setQueueName(entity.getQueueName());
        dto.setWorkerName(entity.getWorkerName());
        return dto;
    }
}
