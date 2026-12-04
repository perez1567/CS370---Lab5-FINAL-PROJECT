package com.example.postsurgeryrecoverylog.recovery;

import java.time.LocalDate;

//Define class advised activity, will allow healthcare providers to create an event
//with a date and title
public class AdvisedActivity {

    public String title;
    public String instructions;
    public LocalDate date;
    public boolean completed;
    public LocalDate completedDate;

    public AdvisedActivity(String title, String instructions,
                           LocalDate date) {

        this.title = title;
        this.instructions = instructions;
        this.date = date;
        this.completed = false;
        this.completedDate = null;
    }
}