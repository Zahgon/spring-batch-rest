package com.github.chrisgleissner.springbatchrest.util.quartz;

import com.github.chrisgleissner.springbatchrest.util.TriggerUtil;
import com.github.chrisgleissner.springbatchrest.util.core.JobBuilder;
import com.github.chrisgleissner.springbatchrest.util.core.JobConfig;
import com.github.chrisgleissner.springbatchrest.util.core.JobParamsDetail;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobDetail;
import org.quartz.Scheduler;
import org.quartz.Trigger;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import static java.lang.String.format;
import static org.quartz.JobBuilder.newJob;
import java.util.Date;

/**
 * Allows to schedule Spring Batch jobs via Quartz by using a
 * {@link #schedule(String, Job, String)} method rather than Spring wiring each
 * job. This allows for programmatic creation of multiple jobs at run-time.
 */
@Slf4j
@Component
public class AdHocScheduler {

    private final JobBuilder jobBuilder;

    private Scheduler scheduler;

    private JobBuilderFactory jobBuilderFactory;

    private StepBuilderFactory stepBuilderFactory;

    @Autowired
    public AdHocScheduler(JobBuilder jobBuilder, Scheduler scheduler, JobBuilderFactory jobBuilderFactory, StepBuilderFactory stepBuilderFactory) {
        this.jobBuilder = jobBuilder;
        this.scheduler = scheduler;
        this.jobBuilderFactory = jobBuilderFactory;
        this.stepBuilderFactory = stepBuilderFactory;
    }

    /**
     * Schedules a Spring Batch job via a future Date. Job referenced via
     * jobConfig's name must be a valid registered bean name for a Job object.
     */
    public synchronized void schedule(JobConfig jobConfig, Date dateToRun) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Schedules a Spring Batch job via a Quartz cron expression. Uses the job name
     * of the provided job.
     */
    public synchronized Job schedule(Job job, String cronExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Schedules a Spring Batch job via a Quartz cron expression. Also registers the
     * job with the specified jobName, rather than the job param's name
     */
    public synchronized Job schedule(String jobName, Job job, String cronExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Schedules a Spring Batch job via a Quartz cron expression. Job referenced via
     * jobConfig's name must be a valid registered bean name for a Job object.
     */
    public synchronized void schedule(JobConfig jobConfig, String cronExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Starts the Quartz scheduler unless it is already started. Necessary for any
     * scheduled jobs to start.
     */
    public synchronized void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void pause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void resume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobBuilderFactory jobs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StepBuilderFactory steps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ===============
    // Private Helpers
    // ===============
    private JobDetail jobDetailFor(String jobName) {
        JobConfig config = new JobConfig();
        config.setName(jobName);
        return this.jobDetailFor(config);
    }

    private JobDetail jobDetailFor(JobConfig jobConfig) {
        JobDetail jobDetail = newJob(QuartzJobLauncher.class).withIdentity(jobConfig.getName(), TriggerUtil.QUARTZ_DEFAULT_GROUP).usingJobData(QuartzJobLauncher.JOB_NAME, jobConfig.getName()).build();
        if (jobConfig.getProperties() != null) {
            jobDetail = new JobParamsDetail(jobDetail, jobConfig.getProperties());
        }
        return jobDetail;
    }
}
