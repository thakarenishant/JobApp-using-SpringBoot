package org.web.jobapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.web.jobapp.Model.JobPost;
import org.web.jobapp.Repo.JobRepo;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepo jobRepo;

    public void saveJob(JobPost job) {
        jobRepo.AddJob(job);
        System.out.println("saveJob called by service");
    }

    public List<JobPost> getJobs(){
        return jobRepo.getJobs();
    }
}
