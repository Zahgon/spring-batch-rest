package com.github.chrisgleissner.springbatchrest.example.core;

import com.github.chrisgleissner.springbatchrest.util.core.JobBuilder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.JobRegistry;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.function.FunctionItemProcessor;
import org.springframework.batch.item.support.CompositeItemProcessor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ClassPathResource;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import static com.google.common.collect.Lists.newArrayList;
import static java.util.Collections.synchronizedList;

@Configuration
@EnableBatchProcessing
@RequiredArgsConstructor
@Slf4j
public class PersonJobConfig {

    static final String JOB_NAME = "personJob";

    static final String LAST_NAME_PREFIX = "lastNamePrefix";

    private final JobBuilderFactory jobs;

    private final StepBuilderFactory steps;

    private final JobRegistry jobRegistry;

    private final Environment environment;

    @Bean
    Job personJob(@Qualifier("personStep") Step personStep) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    Step personStep(@Qualifier("personProcessor") ItemProcessor personProcessor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    FlatFileItemReader<Person> personReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    @StepScope
    ItemProcessor personProcessor(@Qualifier("personNameCaseChange") ItemProcessor personNameCaseChange, @Value("#{jobParameters['" + LAST_NAME_PREFIX + "']}") String lastNamePrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ItemProcessor personNameFilter(String lastNamePrefix) {
        return new FunctionItemProcessor<Person, Person>(p -> {
            log.info("Last name prefix: {}", lastNamePrefix);
            return p.lastName != null && p.lastName.startsWith(lastNamePrefix) ? p : null;
        });
    }

    @Bean
    @StepScope
    ItemProcessor personNameCaseChange(@Value("#{jobParameters['upperCase']}") Boolean upperCaseParam) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    CacheItemWriter<Person> personWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Person {

        private String firstName;

        private String lastName;
    }

    public static class CacheItemWriter<T> implements ItemWriter<T> {

        private final List<T> items = synchronizedList(new LinkedList<>());

        @Override
        public void write(List<? extends T> items) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<T> getItems() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
