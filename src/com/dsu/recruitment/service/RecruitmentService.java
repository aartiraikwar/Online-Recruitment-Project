package com.dsu.recruitment.service;

import java.util.ArrayList;

import com.dsu.recruitment.dao.RecruitmentDao;
import com.dsu.recruitment.model.Job;
import com.dsu.recruitment.model.User;

public class RecruitmentService {

    RecruitmentDao dao = new RecruitmentDao();

    public boolean register(User user) {
        return dao.registerUser(user);
    }

    public boolean login(String username, String password) {
        return dao.loginUser(username, password);
    }

    public boolean addJob(Job job) {
        return dao.addJob(job);
    }

    public ArrayList<Job> viewJobs() {
        return dao.viewJobs();
    }

    public boolean applyJob(String userId, int jobId) {
        return dao.applyJob(userId, jobId);
    }
}