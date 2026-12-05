package com.example.postsurgeryrecoverylog.recovery;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Streak {

    public int recoveryDays;
    public int activityDays;

    public Streak(List<RecoveryEntry> entries,
                  List<AdvisedActivity> activities) {

        updateStreaks(entries, activities);
    }

    public void updateStreaks(List<RecoveryEntry> entries,
                              List<AdvisedActivity> activities) {

        recoveryDays = countConsecutiveDays(
                getRecoveryDates(entries));

        activityDays = countConsecutiveDays(
                getActivityDates(entries, activities));
    }

    // Collect dates containing recovery entries.
    private static Set<LocalDate> getRecoveryDates(
            List<RecoveryEntry> entries) {

        Set<LocalDate> dates = new HashSet<>();

        if (entries != null) {
            for (RecoveryEntry entry : entries) {
                if (entry != null && entry.date != null) {
                    dates.add(entry.date);
                }
            }
        }

        return dates;
    }

    // Collect recorded and completed activity dates.
    private static Set<LocalDate> getActivityDates(
            List<RecoveryEntry> entries,
            List<AdvisedActivity> activities) {

        Set<LocalDate> dates = new HashSet<>();

        // Count activity updates from the recovery log.
        if (entries != null) {
            for (RecoveryEntry entry : entries) {
                if (entry != null
                        && entry.date != null
                        && "Activity Update".equals(entry.type)) {

                    dates.add(entry.date);
                }
            }
        }

        // Count completed provider-advised activities.
        if (activities != null) {
            for (AdvisedActivity activity : activities) {
                if (activity != null
                        && activity.completed
                        && activity.completedDate != null) {

                    dates.add(activity.completedDate);
                }
            }
        }

        return dates;
    }

    // Count consecutive days.
    private static int countConsecutiveDays(
            Set<LocalDate> dates) {

        LocalDate day = LocalDate.now();

        // Preserve yesterday's streak until today ends.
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
        return recoveryDays > 0 || activityDays > 0;
    }

    public boolean hasRecoveryStreak() {
        return recoveryDays > 0;
    }

    public boolean hasActivityStreak() {
        return activityDays > 0;
    }
}