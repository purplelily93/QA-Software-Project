# QA-Software-Project
Java-based mobile app testing project using JUnit 5. Implements black-box, white-box, boundary value, and equivalence partitioning to validate contacts, tasks, and appointments. Ensures reliability through automated unit tests and strong input validation.
📱 CS 320 Project Two: Software Testing & Quality Assurance
👩‍💻 Author

Nicole Lumbert
Southern New Hampshire University
CS 320: Software Testing, Automation, and Quality Assurance

📌 Project Overview

This project focuses on applying unit testing techniques to validate the functionality and reliability of a mobile application developed in Project One. The goal was to ensure that both system requirements and internal logic were properly tested using structured testing strategies.

🧪 Testing Approach

The project incorporates several key software testing techniques:

✔️ Black-Box Testing
Focuses on validating system requirements without examining internal code.
Example:
Verifying field length constraints (e.g., contact ID ≤ 10 characters)
Ensuring phone numbers are exactly 10 digits
✔️ White-Box Testing
Tests internal logic and execution paths.
Example:
Preventing duplicate contact IDs
Ensuring updates only apply to existing records
✔️ Equivalence Partitioning
Groups input data into valid and invalid categories to reduce redundant tests.
Improves testing efficiency while maintaining coverage.
✔️ Boundary Value Analysis
Tests edge cases (minimum and maximum limits).
Example:
Maximum character lengths
Valid vs. invalid input thresholds
🔍 Key Features Tested

The application includes the following modules:

Contact Management
Task Management
Appointment Scheduling
Example Test Cases
testContactIdCannotBeLongerThanTenCharacters()
testPhoneMustBeExactlyTenDigits()
testAddContactRejectsDuplicateId()
testDeleteTaskThrowsWhenIdNotFound()
testAppointmentDateInPastFails()

These tests include:

✅ Positive cases (valid inputs)
❌ Negative cases (invalid inputs)
⚠️ Edge cases (boundary conditions)
⚙️ Tools & Technologies
Language: Java
Testing Framework: JUnit 5
IDE: Eclipse / IntelliJ (or similar)
✅ Test Quality & Design
Each test isolates a single behavior
Uses clear and appropriate assertions
Maintains independence between tests
Minimizes redundancy using structured techniques
Includes validation for:
Null values
Invalid inputs
Data integrity (defensive copying)
💡 Reflection & Insights

This project demonstrates how combining multiple testing strategies improves software quality:

Black-box testing ensures requirements are met
White-box testing ensures internal logic correctness
Equivalence partitioning improves efficiency
Boundary value analysis catches edge-case defects
Additional Testing (Not Fully Implemented)
Integration Testing
System Testing
Acceptance Testing
Performance Testing

These would be essential for scaling this application in a real-world environment.

⚠️ Challenges & Considerations
Avoiding developer bias when testing your own code
Ensuring tests validate failures, not just success cases
Balancing automation setup cost with long-term benefits
🎯 Conclusion

This project highlights the importance of structured testing in software development. By applying multiple testing techniques, the application was validated for both functionality and reliability. These practices are essential for building maintainable, high-quality software systems.

📚 References

García, B. (2017). Mastering Software Testing with JUnit 5. Packt Publishing.
