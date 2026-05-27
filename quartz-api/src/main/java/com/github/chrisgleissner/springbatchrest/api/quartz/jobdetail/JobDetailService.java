package com.github.chrisgleissner.springbatchrest.api.quartz.jobdetail;

import com.github.chrisgleissner.springbatchrest.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import static com.github.chrisgleissner.springbatchrest.util.quartz.QuartzJobLauncher.JOB_NAME;
import static java.lang.String.format;
import static java.time.LocalDateTime.now;
import static java.util.stream.Collectors.toList;
import static org.quartz.impl.matchers.GroupMatcher.jobGroupEquals;

@Slf4j
@Service
public class JobDetailService {

    private final Scheduler scheduler;

    @Autowired
    public JobDetailService(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    public Collection<JobDetail> all(Optional<Boolean> enabled, Optional<String> springBatchJobName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JobDetail jobDetail(String quartzGroupName, String quartzJobName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
