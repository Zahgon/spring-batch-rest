package com.github.chrisgleissner.springbatchrest.api.core.jobexecution.provider;

import org.springframework.batch.core.JobExecution;
import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;

public interface JobExecutionProvider {

    Collection<JobExecution> getJobExecutions(Optional<String> jobNameRegexp, Optional<String> exitCode, int limitPerJob);

    default Comparator<JobExecution> byDescendingTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
