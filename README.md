# Smart Hospital Appointment Management System

A console-based Java 21 application based on Assessment 2C.

## Features

### Module 1: Doctor and Patient Management
- Display predefined doctors
- Search doctors by specialization
- Search sample patients by ID
- Filter doctors with fees above Rs.600
- Sort doctors by consultation fee

### Module 2: Appointment Booking
- Book appointments using patient ID and doctor ID
- Automatically use the doctor's consultation fee
- Search, display, and cancel appointments
- Display appointments scheduled for today
- Prevent duplicate bookings for the same doctor, date, and time
- Validate patient and doctor IDs

### Module 3: Analytics and Async Reports
- Count total, booked, and cancelled appointments
- Calculate revenue from booked appointments
- Group appointments by doctor and identify the busiest doctor
- Generate reports asynchronously

## Requirements
- JDK 21
- IntelliJ IDEA (Community Edition is sufficient)

## Run in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Choose **File > Open** and select this project folder.
3. Set the Project SDK to JDK 21: **File > Project Structure > Project > SDK**.
4. Open `src/Main.java`.
5. Click the green run icon beside `main`.

## Sample data
The five doctor records are copied from the assessment. The assessment does not specify patient records, so four sample patients are provided in `HospitalService.java`:
- 201 Rahul
- 202 Priya
- 203 Aarav
- 204 Ananya

Change these records if your instructor supplies different patient data.

## Example booking
- Patient ID: `201`
- Doctor ID: `101`
- Date: `2026-12-10`
- Time: `10:30`

The application assigns appointment IDs starting at 5001.

## Git commands
Run these in the IntelliJ terminal from the project root:

```bash
git init
git add .
git commit -m "Initial Smart Hospital Management project"
```

Create an empty GitHub repository, then connect it:

```bash
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/SmartHospitalManagement.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username and use your actual repository URL.
