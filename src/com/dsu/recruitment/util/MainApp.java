package com.dsu.recruitment.util;

import java.util.ArrayList;
import java.util.Scanner;

import com.dsu.recruitment.model.Job;
import com.dsu.recruitment.model.User;
import com.dsu.recruitment.service.RecruitmentService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RecruitmentService service = new RecruitmentService();

        while(true) {

            System.out.println("1.Register");
            System.out.println("2.Login");
            System.out.println("3.Add Job");
            System.out.println("4.View Jobs");
            System.out.println("5.Apply Job");
            System.out.println("6.Exit");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                System.out.println("Enter User ID:");
                String id = sc.next();

                System.out.println("Enter Username:");
                String uname = sc.next();

                System.out.println("Enter Password:");
                String pass = sc.next();

                User user = new User(id, uname, pass);

                if(service.register(user)) {
                    System.out.println("Registration Successful");
                }
                else {
                    System.out.println("Registration Failed");
                }

                break;

            case 2:

                System.out.println("Enter Username:");
                String username = sc.next();

                System.out.println("Enter Password:");
                String password = sc.next();

                if(service.login(username, password)) {
                    System.out.println("Login Successful");
                }
                else {
                    System.out.println("Login Failed");
                }

                break;

            case 3:

                System.out.println("Enter Company:");
                String company = sc.next();

                System.out.println("Enter Designation:");
                String desig = sc.next();

                System.out.println("Enter Salary:");
                int sal = sc.nextInt();

                System.out.println("Enter Location:");
                String loc = sc.next();

                Job job = new Job(company, desig, sal, loc);

                if(service.addJob(job)) {
                    System.out.println("Job Added Successfully");
                }
                else {
                    System.out.println("Failed");
                }

                break;

            case 4:

                ArrayList<Job> jobs = service.viewJobs();

                for(Job j : jobs) {
                    System.out.println(j);
                }

                break;

            case 5:

                System.out.println("Enter User ID:");
                String uid = sc.next();

                System.out.println("Enter Job ID:");
                int jid = sc.nextInt();

                if(service.applyJob(uid, jid)) {
                    System.out.println("Applied Successfully");
                }
                else {
                    System.out.println("Failed");
                }

                break;

            case 6:
                System.exit(0);
            }
        }
    }
}