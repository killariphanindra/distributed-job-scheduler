package com.scheduler.distributed_job_scheduler.controller;

import com.scheduler.distributed_job_scheduler.dto.JobDto;
import com.scheduler.distributed_job_scheduler.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/status")
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Job scheduler is running");
    }

    @GetMapping
    public ResponseEntity<List<JobDto>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobDto> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @PostMapping
    public ResponseEntity<JobDto> createJob(@RequestBody JobDto jobDto) {
        return ResponseEntity.ok(jobService.createJob(jobDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobDto> updateJob(@PathVariable Long id,
                                            @RequestBody JobDto jobDto) {
        return ResponseEntity.ok(jobService.updateJob(id, jobDto));
   }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public ResponseEntity<String> getStatistics() {

        long queued = jobService.getAllJobs()
            .stream()
            .filter(j -> "QUEUED".equals(j.getStatus()))
            .count();

        long running = jobService.getAllJobs()
            .stream()
            .filter(j -> "RUNNING".equals(j.getStatus()))
            .count();

        long completed = jobService.getAllJobs()
            .stream()
            .filter(j -> "COMPLETED".equals(j.getStatus()))
            .count();

        return ResponseEntity.ok(
            "Queued : " + queued +
            "\nRunning : " + running +
            "\nCompleted : " + completed
       );
    }
}
