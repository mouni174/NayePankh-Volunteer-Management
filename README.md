# NayePankh Foundation Volunteer & Donation Management System

A simple Java Swing application for managing volunteers, donors, and donations for the NayePankh Foundation.

## Project Structure

- `src/com/nayepankh/`
  - `Person.java` - abstract base class for people in the system.
  - `Volunteer.java` - volunteer class with ID, personal details, and registration date.
  - `Donor.java` - donor class with personal details and donation history.
  - `Donation.java` - donation class with donor name, amount, date, and purpose.
  - `FileManager.java` - handles reading and writing CSV data files for volunteers, donors, and donations.
  - `ReportGenerator.java` - builds a summary report and saves it to a text file.
  - `MainGUI.java` - main Swing UI for interacting with the system.

## Features

- Register volunteers with validation.
- Register donations with donor lookup/update.
- View volunteers and donations in tables.
- Search volunteers by ID or name.
- Search donors by name.
- Search donations by amount or date.
- Edit and delete volunteer records.
- Generate and export a summary report.
- Persist data using CSV files in the user home directory under `NayePankhData`.

## Requirements

- Java 11 or higher.
- Eclipse, IntelliJ IDEA, or any Java IDE.

## How to Run

### Using command line

1. Open terminal or PowerShell.
2. Navigate to the project folder:
   ```powershell
   cd "C:\Users\tmoun\OneDrive\Desktop\Documents\Internship\NayePankhFoundation"
   ```
3. Compile the source code:
   ```powershell
   javac -d bin .\src\com\nayepankh\*.java
   ```
4. Run the application:
   ```powershell
   java -cp bin com.nayepankh.MainGUI
   ```

### Using Eclipse

1. Create a new Java project.
2. Add `src` as the source folder.
3. Copy the `com/nayepankh` package into the source folder.
4. Right-click `MainGUI.java` and select `Run As > Java Application`.

### Using IntelliJ IDEA

1. Create a new Java project.
2. Add the `src` folder as a source root.
3. Copy the `com/nayepankh` package into the source root.
4. Open `MainGUI.java` and run the `main` method.

## Data Files

The application stores data in CSV files automatically at startup and when records change:

- `volunteers.csv`
- `donors.csv`
- `donations.csv`
- `report.txt`

These files are created in the folder:

`%USERPROFILE%\NayePankhData`

## Sample Input

- Add a volunteer:
  - ID: `V001`
  - Name: `Asha Kumar`
  - Age: `22`
  - Email: `asha@example.com`
  - Phone: `9876543210`
  - Address: `Delhi`

- Add a donation:
  - Donor Name: `Ravi Singh`
  - Amount: `1500`
  - Date: `2026-06-14`
  - Purpose: `School supplies`

## Sample Output

- Volunteer table shows the new volunteer record.
- Donation table shows the donation entry.
- Generated report includes:
  - Total volunteers
  - Total donors
  - Total donations collected
  - Highest donation amount

## Notes

- The GUI shows the action buttons vertically.
- The report is saved as `report.txt` in the same data folder.
- Use the table row selection to edit or delete a volunteer.
