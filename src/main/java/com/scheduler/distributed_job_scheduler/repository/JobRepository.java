package com.scheduler.distributed_job_scheduler.repository;

import com.scheduler.distributed_job_scheduler.entity.JobEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<JobEntity, Long> {

    List<JobEntity> findByStatusOrderByPriorityDesc(String status);

}