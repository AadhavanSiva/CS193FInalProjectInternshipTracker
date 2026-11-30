import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

/**
 * Holds the student's list of internships and handles adding, removing,
 * exporting, importing, and checking upcoming deadlines.
 *
 * @author Aadhavan Sivakumar, Purdue CS 193
 * @version Nov 29, 2026
 */

/**
 * Creates a tracker with an empty list of internships.
 */
public class InternshipTracker {


    private ArrayList<Internship> internships;

    public InternshipTracker() {
        this.internships = new ArrayList<>();
    }


/**
 * Adds an internship unless one with the same company and role already exists.
 *
 * @param internship the internship to add
 * @return true if it was added, false if it was a duplicate
 */    
    public boolean add(Internship internship) {
        for (Internship i : internships) {
            if (i.equals(internship)) {
                return false;
            } 
        }
        internships.add(internship);
        return true;
    }
/**
 * Removes the internship that matches the given company and role.
 *
 * @param company the company name of the internship to remove
 * @param role the role of the internship to remove
 * @return true if a matching internship was found and removed, false otherwise
 */
    public boolean remove(String company, String role) {
        for (int i = 0; i < internships.size(); i++) {
            if (internships.get(i).getCompany().equals(company) && internships.get(i).getRole().equals(role)) {
                internships.remove(i);
                return true;
            }
        }
        return false;
    }
/**
 * Writes every internship to a binary file, replacing the file if it already exists.
 *
 * @param filename the name of the file to write to
 * @return true if the file was written, false if an error occurred
 */
    public boolean export(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            for (Internship i : internships) {
                oos.writeObject(i);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

/**
 * Reads internships from a binary file and adds each one to the list,
 * skipping duplicates. Prints each result and a final count of how many
 * were added and how many failed.
 *
 * @param filename the name of the file to read from
 * @return true if the whole file was read, false if the file could not be read
 */
    public boolean importInternships(String filename) {
        int success = 0;
        int failed = 0;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Internship internship = (Internship) ois.readObject();
            while (true) {
                if (add(internship)) {
                    IO.println(internship.toString() + " added successfully.");
                    success++;
                } else {
                    IO.println(internship.toString() + " failed to add, likely a duplicate.");
                    failed++;
                }
                internship = (Internship) ois.readObject();
            }
        } catch (EOFException e) {
            IO.println(success + " internship(s) successfully added.");
            IO.println(failed + " internship(s) failed to add.");
            return true;
        } catch (Exception e) {
            IO.println("File not found please ensure your file exists");
            return false;
        }
        
    }
/**
 * Prints every internship that has not been applied to and is due today
 * or within the next 7 days, along with how many days are left.
 *
 * @return the number of internships that were printed
 */
    public int getDeadlines() {
        LocalDate today = LocalDate.now();
        int upcoming = 0;
        for (Internship i : internships) {
            long days = ChronoUnit.DAYS.between(today, i.getDeadline());
            if(-1 < days && days <= 7 && !(i.getApplied())) {
                
                IO.println(i.toString() + " this is due in " + days + " day(s).");
                upcoming++;
            }
        }
        return upcoming;
    }
}