package com.example.postsurgeryrecoverylog.recovery;

import java.time.LocalDate;

//Define class recovery entry, will allow clients to upload note/photo along with
//date associated
public class RecoveryEntry {
    public Integer painLevel;
    public Integer stressLevel;
    public String type;
    public String note;
    public String photoPath;
    public LocalDate date;

    public RecoveryEntry(String type, String note,
                         String photoPath, LocalDate date) {

        this.type = type;
        this.note = note;
        this.photoPath = photoPath;
        this.date = date;
    }
}