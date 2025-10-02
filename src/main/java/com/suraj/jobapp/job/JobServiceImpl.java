package com.suraj.jobapp.job;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService{

	//private List<Job> jobs = new ArrayList<>();
	private final JobRepository jobRepository;
	@Override
	public List<Job> finaAll() {
		return jobRepository.findAll();
	}

	@Override
	public void createJob(Job job) {
		jobRepository.save(job);
	}

	@Override
	public Job getJobById(Long id) {
		return jobRepository.findById(id).orElse(null);
	}

	@Override
	public boolean deleteByIdJob(Long id) {
		try
		{
			jobRepository.deleteById(id);
			return true;
		}catch(Exception e )
		{
			e.printStackTrace();
			return false;
		}
		
	}

	@Override
	public boolean updatejob(Long id, Job updatedJob) {
		Optional<Job> jobOptional = jobRepository.findById(id);
		if(jobOptional.isPresent())
		{
			Job job = jobOptional.get();
			job.setTitle(updatedJob.getTitle());
			job.setDescription(updatedJob.getDescription());
			job.setLocation(updatedJob.getLocation());
			job.setMaxSalary(updatedJob.getMaxSalary());
			job.setMinSalary(updatedJob.getMinSalary());
			jobRepository.save(job);
			return true;
		}
		return false;
	}
}
