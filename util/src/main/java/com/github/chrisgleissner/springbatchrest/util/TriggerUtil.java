package com.github.chrisgleissner.springbatchrest.util;

import static org.quartz.TriggerBuilder.newTrigger;
import java.util.Date;
import org.quartz.CronScheduleBuilder;
import org.quartz.Trigger;

public class TriggerUtil {

    // Defined for clarity - passing in null is not obvious to what is happening
    // under the covers
    public static final String QUARTZ_DEFAULT_GROUP = null;

    public static Trigger triggerFor(String cronExpression, String jobName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Trigger triggerFor(String cronExpression, String jobName, String groupName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Trigger triggerFor(Date dateToRun, String jobName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Trigger triggerFor(Date dateToRun, String jobName, String groupName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
