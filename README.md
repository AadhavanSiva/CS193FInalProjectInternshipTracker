# Internship Tracker

  This project is a command line tool that serves as an internship tracker written entirely in Java where students can add internships that they plan on or have already applied to, export/import the data they entered and scan through all their internships to check for upcoming deadlines.

## The Problem

  Due to the increased competitiveness of the computer science field, students are forced to apply to hundreds of internships just in the hopes of even landing a few interviews.  While applying to these internships is a hassle, keeping track of them all can be even more troublesome.  That's why I decided to build an internship tracker that lets students save internships that they want to or already have applied to alongside the company name, role, deadlines and the current status of their application. The tool not only allows students to add and remove internships but also reminds them of upcoming internships so they don't miss any deadlines. Students can export their list to a file and import it again in a later session. 

  ## How It Works

  First the student is given 4 options each one preceded by a number from 1 to 4. 
  
  - 1 is to add or remove.

    - After the student types 1 they must choose "a" or "r".
      
      - If they choose "a" the program will ask the name of company, the role, whether the student has applied or not, the current status of the application and the deadline.            Values are checked while entering to be valid, if anything is invalid the student will be guided towards the right format.  If the internship is not a duplicate                  following these steps will add a new internship to the internship tracker.  If it is a duplicate, determined by company name and role, then the program fails to add              the internship and tells the student why it failed.
        
      - If they choose "r" instead of add the program asks for company name and role, then searches through the internships to find any matches. If there is a match that                 internship gets removed and the student is notified. If no such internship exists the student is notified that the internship doesn't exist.
         
  - If the student chooses 2 they must choose "e" or "i".
    
    - If they choose "e" the program asks for a filename and if that file already exists its contents are overwritten or else it creates a new file.  The file must also follow         certain formatting rules enforced by the program such as ending with .ser or .dat and then it will convert all the internship data into binary data into the given file.
       
    - If the student choose "i" the program asks for a file again but except this time it imports data from the file given into the internship tracker, importing data does not         overwrite data in the list however duplicates won't be imported.
      
  - If the student chooses 3 the program goes through all internships and prints the internships that have an upcoming deadline in the next 7 days and they haven't applied. 3        also returns the number of internships that are near their deadline.
    
  - If the student chooses 4, the data is automatically saved into a file called internshipData.ser, informs the student where the data has been stored and exits the program. 

As for the code organization main.java is where the while loop that keeps the program running lives alongside the only copy of the internship tracker. Internship.java contains the internship class which serves as an object to store internship details like name of company.  InternshipTracker.java is a class that is used to keep track of all the internships and perform actions like add, remove, export, etc.  Most of the functionality of the internship tracker lives here.

  ![System diagram](SystemDiagram.png)

  ## Setup and Usage

  Requirements:
  - JDK version 25 or higher. 
  - this can be checked by running java -version.

  Clone:
  - cd into the folder you want the clone to exist in.
  - git clone https://github.com/AadhavanSiva/CS193FInalProjectInternshipTracker

  In order to run:
  - cd CS193FInalProjectInternshipTracker/src
  - java main.java

```
Enter a Command 1:Add/remove 2:Import/Export 3:Deadlines 4:Quit :
1
So you want to add or remove(a/r):
a
Enter the company name:
nvidia
Enter the role you are applying for:
swe intern
Have you applied to this internship(y/n):
n
if you have applied enter the current status(a for accepted, w for waiting, r for rejection):
w
Enter the deadline(yyyy-mm-dd):
2026-12-02
Internship at nvidia for swe intern added successfully.
Enter a Command 1:Add/remove 2:Import/Export 3:Deadlines 4:Quit :
1
So you want to add or remove(a/r):
a
Enter the company name:
nvidia
Enter the role you are applying for:
swe intern
Have you applied to this internship(y/n):
n
if you have applied enter the current status(a for accepted, w for waiting, r for rejection):
w
Enter the deadline(yyyy-mm-dd):
2026-12-02
Failed to add internship, likely a duplicate entry.
Enter a Command 1:Add/remove 2:Import/Export 3:Deadlines 4:Quit :
1
So you want to add or remove(a/r):
a
Enter the company name:
google
Enter the role you are applying for:
swe intern
Have you applied to this internship(y/n):
n
if you have applied enter the current status(a for accepted, w for waiting, r for rejection):
w
Enter the deadline(yyyy-mm-dd):
12-31-2026
Please follow the given format for deadline submission
Enter the deadline(yyyy-mm-dd):
2027-01-15
Internship at google for swe intern added successfully.
Enter a Command 1:Add/remove 2:Import/Export 3:Deadlines 4:Quit :
3
Internship at nvidia for the role swe intern. Has applied: false. Deadline to apply is 2026-12-02. this is due in 3 day(s).
There are 1 internship(s) deadlines upcoming within 7 days
Enter a Command 1:Add/remove 2:Import/Export 3:Deadlines 4:Quit :
1
So you want to add or remove(a/r):
r
Enter the company name:
google
Enter the role you are applying for:
swe intern
Internship at google as a swe intern removed successfully
Enter a Command 1:Add/remove 2:Import/Export 3:Deadlines 4:Quit :
2
So you want to import or export(i/e):
e
Enter the file name:
demo.ser
Successfully stored internship data to demo.ser
Enter a Command 1:Add/remove 2:Import/Export 3:Deadlines 4:Quit :
4
Thank you for using Aadhavan's Internship tracker, your data has been saved at internshipData.ser, goodbye for now.
```
## Demo

[Watch the demo video](https://www.youtube.com/watch?v=R9g9ZS5L9Ic)


## Roadmap

- [x] Main menu loop that keeps running until the user quits
- [x] Internship class with company, role, applied, status, and deadline
- [x] Add internships, with duplicate detection by company and role
- [x] Remove internships
- [x] Export internships to a binary file
- [x] Import internships from a binary file
- [x] Save data automatically on quit
- [x] Deadline reminders for internships due within 7 days
- [ ] Edit any field of an existing internship
- [ ] Custom fields, such as a referral contact
- [ ] Export to Excel

## Changes From the Plan

I focused on the core features, so a few things in my original plan changed:

- **No User class.** I planned a User class with an ID and a list of internships. The program is single-user, so I replaced it with an InternshipTracker class that holds the list and handles add, remove, export, and import.
- **No Excel export.** Binary export and import already let students move their data between sessions, and Excel would have needed outside libraries. I kept the project to core Java.
- **No custom fields.** Letting students add their own fields was more complex than I could build well in the time I had, so the fields are fixed: company, role, applied, status, and deadline.
- **No editing existing internships.** Students can remove an internship and add it again to change it.
- **No automatic load on startup.** Data is saved automatically on quit, and students bring it back with import (option 2) in their next session.
- **Reminders only show internships not yet applied to.** Option 3 lists internships due within 7 days that the student hasn't applied to, since those are the ones that need attention.

## Tech Stack

- **Java 25+**, using a compact source file (`void main()`) and `IO.readln` / `IO.println` for input and output
- **`java.util.ArrayList`** to hold the internships
- **`java.io`** (`ObjectOutputStream`, `ObjectInputStream`, `FileOutputStream`, `FileInputStream`) to export and import internships as binary files
- **`java.time`** (`LocalDate`, `ChronoUnit`) to store deadlines and count the days until they're due
- **Git and GitHub** for version control, with a branch for the deadline reminders feature

