package com.company.fundoo_notes.config;

import com.company.fundoo_notes.batch.NoteExportProcessor;
import com.company.fundoo_notes.batch.NoteExportWriter;
import com.company.fundoo_notes.dto.note.NoteResponseDTO;
import com.company.fundoo_notes.entity.Note;
import com.company.fundoo_notes.repository.NoteRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.data.builder.RepositoryItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Map;

@Configuration
public class BatchConfig {

    // Define the RepositoryItemReader bean HERE
    // This is what was missing — Spring couldn't find it
    @Bean
    public RepositoryItemReader<Note> noteReader(NoteRepository noteRepository) {
        return new RepositoryItemReaderBuilder<Note>()
                .name("noteReader")
                .repository(noteRepository)
                .methodName("findAll")
                .arguments()
                .sorts(Map.of("id", Sort.Direction.ASC))
                .pageSize(10)
                .build();
    }

    @Bean
    public Job exportNotesJob(JobRepository jobRepository, Step exportStep) {
        return new JobBuilder("exportNotesJob", jobRepository)
                .start(exportStep)
                .build();
    }

    @Bean
    public Step exportStep(JobRepository jobRepository,
                           PlatformTransactionManager transactionManager,
                           RepositoryItemReader<Note> noteReader,
                           NoteExportProcessor processor,
                           NoteExportWriter writer) {
        return new StepBuilder("exportStep", jobRepository)
                .<Note, NoteResponseDTO>chunk(10, transactionManager)
                .reader(noteReader)
                .processor(processor)
                .writer(writer)
                .build();
    }
}