import java.io.Serializable;
import java.time.LocalDate;

/**
 * Represents one internship the student is tracking, including the company,
 * role, whether they have applied, the application status, and the deadline.
 * Two internships are considered the same if they have the same company and role.
 *
 * @author Aadhavan Sivakumar, Purdue CS 193
 * @version Nov 29, 2026
 */

/**
 * Creates an internship. Company, role, and status are stored in lowercase.
 *
 * @param company the name of the company
 * @param role the role being applied for
 * @param applied whether the student has applied
 * @param status the application status (a, w, or r)
 * @param deadline the application deadline
 */

public class Internship implements Serializable {
    private String company;
    private String role;
    private Boolean applied;
    private String status;
    private LocalDate deadline;

    public Internship(String company, String role, Boolean applied, String status, LocalDate deadline) {
        this.company = company.toLowerCase();
        this.role = role.toLowerCase();
        this.applied = applied;
        this.status = status.toLowerCase();
        this.deadline = deadline;

    }

    public String getCompany() {
        return this.company;
    }
    public String getRole() {
        return this.role;
    }
    public Boolean getApplied() {
        return this.applied;
    }
    public String getStatus() {
        return this.status;
    }
    public LocalDate getDeadline() {
        return this.deadline;
    }


    public void setCompany(String company) {
        this.company = company;
    } 
    public void setRole(String role) {
        this.role = role;
    }
    public void setApplied(Boolean applied) {
        this.applied = applied;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    @Override
    public String toString() {
        return "Internship at " + company + " for the role " + role + ". Has applied: "  +  applied +  ". Deadline to apply is " + deadline + "."; 
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Internship i) {
            return i.getCompany().equals(company) && i.getRole().equals(role);
        } 
        return false;
    }
    

}