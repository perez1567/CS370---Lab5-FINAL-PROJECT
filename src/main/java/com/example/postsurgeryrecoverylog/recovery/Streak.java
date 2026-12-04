package com.example.postsurgeryrecoverylog.recovery;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//Tracks consecutive days of recovery logging and completed activities.
public class Streak {

    public int recoveryDays;
    public int activityDays;

    public Streak(List<RecoveryEntry> entries, List<AdvisedActivity> activities) {
        recoveryDays = countConsecutiveDays(getRecoveryDates(entries));
        activityDays = countConsecutiveDays(getCompletedActivityDates(activities));
    }

    private static Set<LocalDate> getRecoveryDates(List<RecoveryEntry> entries) {
        Set<LocalDate> dates = new HashSet<>();

        for (RecoveryEntry entry : entries) {
            dates.add(entry.date);
        }

        return dates;
    }

    private static Set<LocalDate> getCompletedActivityDates(
            List<AdvisedActivity> activities) {

        Set<LocalDate> dates = new HashSet<>();

        for (AdvisedActivity activity : activities) {
            if (activity.completed && activity.completedDate != null) {
                dates.add(activity.completedDate);
            }
        }

        return dates;
    }

    private static int countConsecutiveDays(Set<LocalDate> dates) {
        LocalDate day = LocalDate.now();

        // Keep yesterday's streak active until the user records something today.
        if (!dates.contains(day)) {
            day = day.minusDays(1);
        }

        int count = 0;

        while (dates.contains(day)) {
            count++;
            day = day.minusDays(1);
        }

        return count;
    }

    public boolean hasStreak() {
        return recoveryDays > 1 || activityDays > 1;
    }
}