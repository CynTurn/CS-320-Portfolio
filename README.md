# CS 320 Software Testing, Automation, and Quality Assurance

This repository contains selected work from my CS 320 course at Southern New Hampshire University. The artifacts demonstrate my experience writing JUnit tests, applying testing strategies to software requirements, and reflecting on software quality.

## Portfolio Artifacts

### Project One: Contact Service

- [Contact.java](Contact.java)
- [ContactService.java](ContactService.java)
- [ContactTest.java](ContactTest.java)
- [ContactServiceTest.java](ContactServiceTest.java)

### Project Two: Summary and Reflections

- [Summary and Reflections Report](CS320_Project_Two_Summary_and_Reflections.docx)

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I can improve functionality by translating requirements into tests for expected, invalid, and boundary values, then rerunning those tests after changes. In Project One, my combined JUnit run passed all 65 tests. The project had 81.3% overall instruction coverage, and all six implementation classes reached 100% instruction coverage. These results are useful evidence, but coverage alone cannot prove that software is defect-free.

Security also requires deliberate attention. I would validate input, protect sensitive information, review access controls, and use security testing appropriate to the system. Project One focused on unit testing service requirements and did not include dedicated security testing.

### How do I interpret user needs and incorporate them into a program?

I start by clarifying what users need the software to do and translating each requirement into observable behavior. I consider normal use as well as edge cases, then check that the implementation matches those expectations. Feedback on my Contact Service helped me consider the need to update one field without unintentionally changing the rest of a contact. It also showed me how separate update methods can make a service easier to use.

### How do I approach designing software?

I begin with the requirements and divide the work into clear responsibilities, such as data classes and services. I use validation to protect object state and choose data structures that fit the required operations. In Project One, reusable validation methods helped avoid duplicated checks, and the services used `HashMap` collections for ID-based lookups. Immutable attributes and defensive copying also helped protect appointment data. I use test results and feedback to improve a design rather than assuming the first implementation is the best one.
