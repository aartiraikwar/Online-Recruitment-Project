package com.dsu.recruitment.dao;

import java.sql.*;
import java.util.ArrayList;

import com.dsu.recruitment.conns.MyConnection;
import com.dsu.recruitment.model.Job;
import com.dsu.recruitment.model.User;

public class RecruitmentDao {

    Connection con;
    PreparedStatement pstmt;
    ResultSet rs;

    MyConnection mc = new MyConnection();

    public boolean registerUser(User user) {

        try {

            con = mc.getConnection();

            pstmt = con.prepareStatement(
                    "insert into users values(?,?,?)");

            pstmt.setString(1, user.getUserId());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getPassword());

            pstmt.execute();

            return true;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean loginUser(String username, String password) {

        try {

            con = mc.getConnection();

            pstmt = con.prepareStatement(
                    "select * from users where username=? and password=?");

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            rs = pstmt.executeQuery();

            if(rs.next()) {
                return true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean addJob(Job job) {

        try {

            con = mc.getConnection();

            pstmt = con.prepareStatement(
                    "insert into jobs(company,designation,salary,location) values(?,?,?,?)");

            pstmt.setString(1, job.getCompany());
            pstmt.setString(2, job.getDesignation());
            pstmt.setInt(3, job.getSalary());
            pstmt.setString(4, job.getLocation());

            pstmt.execute();

            return true;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public ArrayList<Job> viewJobs() {

        ArrayList<Job> jobs = new ArrayList<Job>();

        try {

            con = mc.getConnection();

            pstmt = con.prepareStatement("select * from jobs");

            rs = pstmt.executeQuery();

            while(rs.next()) {

                Job j = new Job();

                j.setJobId(rs.getInt(1));
                j.setCompany(rs.getString(2));
                j.setDesignation(rs.getString(3));
                j.setSalary(rs.getInt(4));
                j.setLocation(rs.getString(5));

                jobs.add(j);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return jobs;
    }

    public boolean applyJob(String userId, int jobId) {

        try {

            con = mc.getConnection();

            pstmt = con.prepareStatement(
                    "insert into applications(userId,jobId,status) values(?,?,?)");

            pstmt.setString(1, userId);
            pstmt.setInt(2, jobId);
            pstmt.setString(3, "Applied");

            pstmt.execute();

            return true;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}