package com.scheduler.distributed_job_scheduler.util;

public class JobUtils {

    public static String normalizeJobName(String name) {
        return name == null ? null : name.trim().toLowerCase();
    }
}
