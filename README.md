# CS-320 Software Testing and Automation Reflection

# How can I ensure that my code, program, or software is functional and secure?

To ensure that my code is functional and secure, I believe it is important to follow good coding practices and consistently test the application throughout development. During my contact service, task service, and appointment service projects, I use J unit five to create unit tests that verified each service met the customer's requirements. I tested both valid and invalid inputs, including Noel values, duplicate IDs, and incorrect phone numbers, and invalid appointment dates. I also implemented input validation and exception handling to prevent incorrect information from being stored or existing data from being modified. After refactoring my code, I ran my tests to verify that the application continued to function correctly. I understand that unit testing alone does not guarantee security, so additional security testing and code reviews are also important. Using tools such as OWAS dependency check define known vulnerabilities in my code. to help improve security. However, manual review is still needed because the dependency check can show false positives.

# How do I interpret user needs and incorporate them into a program?

When interpreting user needs I start by reviewing the requirements given by the customer and work to understand how the application should function. I then break down the requirements into smaller components that can be implemented and tested individually. An example of this, the contact service required phone numbers to contain exactly 10 digits, while the appointment service required appointments to have valid dates that were not in the past. I incorporated these requirements by creating validation methods and writing JUnit tests to verify that the services handled both invalid and valid inputs correctly.

# How do I approach designing software?
