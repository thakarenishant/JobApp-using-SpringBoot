package org.web.jobapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.web.jobapp.Model.JobPost;
import org.web.jobapp.Service.JobService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class HomeController {
    @Autowired
    private JobService jobService;
    @GetMapping({"/","/home"})
    public String home() {
        System.out.println("Home Controller called");
        return "Home";
    }
    @GetMapping("/viewalljobs")
    public String viewalljobs(Model model) {
        List<JobPost>jobPost=jobService.getJobs();
        model.addAttribute("jobPosts",jobPost);

        System.out.println("viewalljobs called");
        return "ViewAllJob";
    }
    @GetMapping("/addjob")
    public String AddJob(){
        System.out.println("AddJob called");
        return "AddJob";
    }
    @PostMapping("/handleForm")
    public String handleForm(@ModelAttribute JobPost job, Model model) {
        System.out.println("handleForm called");
        System.out.println("Received job: " + job);
        jobService.saveJob(job);
        model.addAttribute("jobPost", job);

        return "Success";
    }



}
