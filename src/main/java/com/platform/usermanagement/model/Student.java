package com.platform.usermanagement.model;

public class Student extends User {

    private String interestedSkills;

    public Student() {
        setRole(Role.STUDENT);
    }

    public String getInterestedSkills() { return interestedSkills; }
    public void setInterestedSkills(String interestedSkills) { this.interestedSkills = interestedSkills; }
}