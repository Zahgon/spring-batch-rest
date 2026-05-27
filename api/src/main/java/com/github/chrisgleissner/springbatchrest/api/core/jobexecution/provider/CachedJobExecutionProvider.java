package com.github.chrisgleissner.springbatchrest.api.core.jobexecution.provider;

import com.github.chrisgleissner.springbatchrest.util.core.property.JobExecutionAspect;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.EvictingQueue;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.JobExecution;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import static com.google.common.collect.ImmutableList.copyOf;

/**
 * Provides information for recent {@link JobExecution}s and is faster than {@link AllJobExecutionProvider} if a large
 * number of executions exists.
 */
@Slf4j
@Component
public class CachedJobExecutionProvider implements Consumer<JobExecution>, JobExecutionProvider {

    private final int cacheSize;

    private final AllJobExecutionProvider allJobExecutionProvider;

    private final Map<String, JobExecutions> jobExecutionsByJobName = new ConcurrentSkipListMap<>(String::compareToIgnoreCase);

    public CachedJobExecutionProvider(JobExecutionAspect executionAspect, AllJobExecutionProvider allJobExecutionProvider, @Value("${com.github.chrisgleissner.springbatchrest.jobExecutionCacheSize:100}") int jobExecutionCacheSize) {
        executionAspect.register(this);
        this.allJobExecutionProvider = allJobExecutionProvider;
        this.cacheSize = jobExecutionCacheSize;
    }

    @VisibleForTesting
    Map<String, JobExecutions> getJobExecutionsByJobName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<JobExecution> getJobExecutions(Optional<String> jobNameRegexp, Optional<String> exitCode, int limitPerJob) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class JobExecutions {

        private final Map<String, Queue<JobExecution>> jobExecutionsByExitCode = new HashMap<>();

        private final Queue<JobExecution> jobExecutions = EvictingQueue.create(cacheSize);

        private final ReadWriteLock lock = new ReentrantReadWriteLock();

        Collection<JobExecution> getJobExecutions(Optional<String> exitCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void add(JobExecution jobExecution) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public void accept(JobExecution je) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
