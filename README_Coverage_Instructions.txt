Coverage and Test Instructions

This submission now includes a Maven pom.xml configured for:
- JUnit 5 test execution
- JaCoCo code coverage reporting
- Mixed folder structure where production classes and test classes are in the same project tree

How to run tests:
1. Open a terminal in the project root.
2. Run: mvn clean test

How to view the coverage report:
1. After the tests finish, open this file in a browser:
   target/site/jacoco/index.html

Why this was added:
- The Project One rubric includes a test coverage criterion.
- This pom.xml makes it easier to generate a formal coverage report to document whether the project meets the 80% or higher target.

Important note:
- The code comments and testing-technique explanations were kept.
- This file does not change the program logic. It only adds a reliable way to run the tests and generate coverage evidence.
