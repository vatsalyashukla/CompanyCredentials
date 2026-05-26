# **Hands-On Task: RestAssured Project Setup**

This hands-on exercise focuses on setting up a RestAssured project for API automation testing. You will configure **Maven**, install necessary tools, and write your first automated API test using **TestNG** and **RestAssured**.

---

## **Objective**

By the end of this task, you will:
1. Learn how to set up and manage a RestAssured project using **Maven** as the build tool.
2. Use **TestNG** as the test framework to manage and execute API tests.
3. Create the necessary configuration files and write your first automated RestAssured test case within your IDE.
4. Set up a modular project structure to enable extensibility for future tests.

---

## **Prerequisites**
Before starting, ensure the following requirements are met:
1. **Java Development Kit (JDK)** installed on your machine (**Java 11** or later recommended).
   - Verify the installation by running `java -version` in the terminal.
2. Integrated Development Environment (IDE) like **IntelliJ IDEA** or **Eclipse** installed.
3. Basic familiarity with **TestNG**, Maven, and RESTful API concepts.

---

## **Hands-On Task: RestAssured Project Setup**

Follow the steps below to set up and configure the project.

---

### **Step 1: Set Up Maven Project**
1. Open your IDE (IntelliJ IDEA or Eclipse) and create a new **Maven project**.
   - In IntelliJ IDEA, select **File > New > Project**, choose **Maven**, and configure the project details.
   - In Eclipse, select **File > New > Maven Project** and configure the project details.
2. Provide the following details for the project:
   - **Group ID**: Choose a unique identifier for your project (e.g., `com.restassured`).
   - **Artifact ID**: Specify a name for your project (e.g., `restassured-tests`).
   - **Version**: Use default project versioning (e.g., `1.0-SNAPSHOT`).
3. Once the project is created, open the **Maven POM file (`pom.xml`)** where dependency management will be handled.

---

### **Step 2: Add Required Dependencies**
1. Open the `pom.xml` file in your Maven project.
2. Add the necessary dependencies for the following:
   - **RestAssured**: To automate API requests and perform validations.
   - **TestNG**: To manage and run your test flows.
   - **JSON Parsing Library**: To handle JSON responses efficiently.
3. Save the file and allow Maven to automatically download and resolve the dependencies.

---

### **Step 3: Create Basic Test Class**
1. Navigate to the Maven `src/test/java` directory in your project structure.
2. Create a new **Java test class** named `SampleTest` to hold your test methods.
3. Set up your test class to automate the following endpoint from the **JSONPlaceholder API**:
   - **Endpoint**: `GET https://jsonplaceholder.typicode.com/posts/1`
   - **Expected Output**:
     - Status Code: `200 OK`.
     - Headers: Validate `Content-Type` as `application/json; charset=utf-8`.
     - Body: Validate that the response matches the post with `id: 1`.

4. Implement the test class to:
   - Use RestAssured to send the **GET** request to the endpoint.
   - Validate response attributes (e.g., status code, headers, and body content).
   - Add assertions using TestNG to verify the correctness of the response.

NOTE: Ensure your test is reusable and modular for future automation workflows.

---

### **Step 4: Configure TestNG**
1. Create a `testng.xml` configuration file at the root of your test directory.
2. Add your test classes to the `testng.xml` file to define the execution flow for your tests.
3. Validate that the TestNG plugin in your IDE is correctly installed and enabled.

---

### **Step 5: Run Your First Test**
1. Run your TestNG test suite using the TestNG plugin in your IDE or by directly running the `testng.xml` file.
2. Verify the following in the test output:
   - **Status Code Validation**: Ensure the response has a `200 OK` status code.
   - **Content-Type Validation**: Ensure the header matches `application/json; charset=utf-8`.
   - **Body Validation**: Ensure the response body contains valid post details (e.g., id, title, body, and userId).

---

### **Step 6: Organize the Project**
1. For better test management:
   - Create separate directories for reusable configuration files, utility classes, and test classes.
   - Use meaningful names for classes and methods to reflect their purpose (e.g., `LoginTests`, `GetUserDetailsTest`).
2. Check the project structure for modularity and clean organization suitable for scaling.

---

## **Deliverables**
1. Push the project files to the provided Git repository:
   - Ensure the repository contains:
     - `pom.xml` file with all the dependencies added.
     - Your test classes organized under the `src/test/java` directory.
     - A properly configured `testng.xml` file to execute tests.
   - Check that the files and folders are cleanly organized according to best practices.
2. Provide a **README.md** file in the repository summarizing:
   - Project setup instructions.
   - Steps for running the tests.

---

## **Evaluation Criteria**
Your submission will be evaluated based on:
1. **Correctness**: Does the project compile successfully, and do the tests execute as expected?
2. **Dependency Configuration**: Are all required dependencies added and functional in the `pom.xml` file?
3. **Test Implementation**: Are test methods properly designed and capable of validating REST API responses?
4. **Project Organization**: Is the project structure clean, modular, and extensible?
5. **Git Best Practices**: Are commits meaningful, and is the repository well-organized?

---

## **Bonus Task (Optional)**
- Automate the following additional endpoints of the **JSONPlaceholder API**:
  - **GET** comments for a specific post: `https://jsonplaceholder.typicode.com/comments?postId=1`.
  - **POST** new data to create a resource: `https://jsonplaceholder.typicode.com/posts`.
- Explore and create utility classes for response handling and validation.

---

## **By the End of This Task**
- You will have set up a fully working **RestAssured** project using Maven and TestNG.
- You will understand how to configure dependencies, create modular test cases, and manage tests using TestNG.
- You will learn to organize your project for scalability and maintainability in future automation workflows.

---