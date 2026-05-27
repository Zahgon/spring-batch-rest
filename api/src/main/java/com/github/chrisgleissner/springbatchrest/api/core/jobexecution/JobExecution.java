package com.github.chrisgleissner.springbatchrest.api.core.jobexecution;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.github.chrisgleissner.springbatchrest.util.DateUtil;
import com.google.common.base.Throwables;
import lombok.Builder;
import lombok.Value;
import org.springframework.batch.core.BatchStatus;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collection;
import static java.util.stream.Collectors.toList;

@Value
@Builder
public class JobExecution implements Comparable<JobExecution> {

    private static final String EXIT_CODE = "exitCode";

    private static final String EXIT_DESCRIPTION = "exitDescription";

    public static JobExecution fromSpring(org.springframework.batch.core.JobExecution je) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long id;

    private long jobId;

    private String jobName;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String exitCode;

    private String exitDescription;

    @JsonSerialize(using = BatchStatusSerializer.class)
    private BatchStatus status;

    private Collection<String> exceptions;

    @Override
    public int compareTo(JobExecution o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class BatchStatusSerializer extends JsonSerializer<BatchStatus> {

        @Override
        public void serialize(BatchStatus batchStatus, JsonGenerator jsonGen, SerializerProvider serializerProvider) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
