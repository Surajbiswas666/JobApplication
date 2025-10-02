package com.suraj.jobapp.job;

import java.util.List;

public interface JobService {

	List<Job> finaAll();
	void createJob(Job job);
	Job getJobById(Long id);
	boolean deleteByIdJob(Long id);
	boolean updatejob(Long id, Job job);
	
}
