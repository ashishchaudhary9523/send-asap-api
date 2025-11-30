package com.backend.filesharing.scheduler;

import com.backend.filesharing.service.FileService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DeleteExpiredFiles implements Job {

    @Autowired
    private FileService fileService;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        fileService.deleteFile();
    }
}
