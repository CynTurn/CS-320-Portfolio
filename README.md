# CS 320 Software Testing, Automation, and Quality Assurance

This repository contains selected work from my CS 320 course. It demonstrates my experience writing JUnit tests, applying testing strategies to software requirements, and reflecting on software quality.

## Portfolio Artifacts

### Project One: Contact Service
- `Contact.java`
- `ContactService.java`
- `ContactTest.java`
- `ContactServiceTest.java`

### Project Two: Summary and Reflections
- `CS320_Project_Two_Summary_and_Reflections.docx`

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I can improve functionality by turning requirements into test cases for expected, invalid, and boundary values, then rerunning those tests after changes. In CS 320, JUnit helped me check the Contact, Task, and Appointment requirements and catch changes that could affect existing behavior. Coverage gives useful evidence about which code ran, but it does not prove that software is free of defects. Security also requires deliberate checks, such as validating input, protecting sensitive data, reviewing access controls, and using security testing appropriate to the system.

### How do I interpret user needs and incorporate them into a program?

I start by clarifying what the user needs the software to do and translating each requirement into observable behavior. I consider normal use as well as edge cases, then check that the implementation matches those expectations. Feedback on my Contact Service helped me think more carefully about independent field updates and how an update should preserve the rest of a contact’s information.

### How do I approach designing software?

I begin with the requirements and divide the work into clear responsibilities, such as data classes and services. I use validation to protect object state, choose data structures that fit the operations, and keep the design straightforward to test and maintain. I also use feedback and test results to improve the design rather than assuming the first implementation is the best one.
