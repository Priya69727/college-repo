
package com.platform.usermanagement.model;

public class Alumni extends User {

    private String skills;
    private String industry;

    public Alumni() {
        setRole(Role.ALUMNI);
    }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }
}