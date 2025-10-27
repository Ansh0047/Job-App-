package com.example.JobApp;

import com.example.JobApp.model.JobPost;
import com.example.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;


// This is a Controller for mapping the http requests
@Controller
public class JobController {

    @Autowired
    private JobService service;

    @GetMapping ({"/", "home"})
    public String home(){
        System.out.println("home controller called");
        return "home";
    }

    @GetMapping ("/addjob")
    public String addJob() {
        System.out.println("add job controller called");
        return "addjob";
    }

    @PostMapping ("/handleForm")
    public String handleForm (JobPost jobPost){
        System.out.println("handleForm controller called");
        service.addJob(jobPost);
        return "success";
    }

    @GetMapping ("/viewalljobs")
    public ModelAndView viewAllJobs(ModelAndView mv){
        System.out.println("view all jobs controller called");
        List<JobPost> jobPosts = service.getAllJobs();

        mv.addObject("jobPosts",jobPosts);
        mv.setViewName("viewalljobs");

        return mv;
    }
}
