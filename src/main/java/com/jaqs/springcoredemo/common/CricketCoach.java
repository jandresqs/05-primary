package com.jaqs.springcoredemo.common;

import org.springframework.stereotype.Component;

@Component  //Marks the Class as a Spring Bean -
            // Makes it available for injection
public class CricketCoach implements Coach{

    @Override
    public String getDailyWorkout() {
        return "Practice fast bowling for 15 minutes!";
    }
}
