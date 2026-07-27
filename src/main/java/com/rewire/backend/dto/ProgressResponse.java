package com.rewire.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProgressResponse {

    private int protocolHour;
    private int protocolTotalHours;
    private boolean protocolCompleted;
    private int currentStreak;
    private int longestStreak;
    private int chaptersRead;
    private int sosUsedCount;
}
