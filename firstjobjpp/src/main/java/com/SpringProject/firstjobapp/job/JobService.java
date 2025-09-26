package com.SpringProject.firstjobapp.job;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public interface JobService {

    public List<Job> findAll();

    public void createJob(Job job) ;

    public Job findById(Long id);

    boolean deleteJobById(Long id);


    boolean updateJobById(Long id, Job updateJob);
}
