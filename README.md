# Online Examination System

The **Online Examination System** is a web-based Java application developed using **Spring Boot**, **Thymeleaf**, and **MySQL**, designed to facilitate secure and automated testing for users. The system supports multiple-choice exams, real-time timers, profile management, and persistent exam results.

---

## Features

### 1. User Authentication
- Secure login and logout using **Spring Security**.
- Passwords stored safely with **BCrypt hashing**.
- Session management prevents unauthorized access and multiple logins.

### 2. Profile Management
- View and update personal details (full name, email, contact).
- Change password securely with old password verification.
- Display previous exam results and scores.

### 3. MCQ Examination
- Attempt multiple-choice questions fetched from the database.
- Each question allows one option selection, preserved until submission.
- User-friendly interface with navigation and selection.

### 4. Timer & Auto-Submit
- Countdown timer for exams.
- Automatic submission on timer expiry.
- Manual submission option available.

### 5. Result Handling
- Scores, correct answers, and total questions calculated.
- Exam results stored in the database.
- Results displayed on the profile page.

---

## Technologies Used
- **Backend:** Java 21+, Spring Boot, Spring Security, JPA/Hibernate  
- **Frontend:** Thymeleaf, HTML, CSS, JavaScript  
- **Database:** MySQL (or H2 for testing)  
- **Security:** BCrypt password encoding, session management  

---

## Project Structure
