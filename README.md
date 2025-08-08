# iOS Scheduling Automation

## Introduction

The **iOS Scheduling Automation Framework** is a comprehensive, modular solution designed for automating mobile application testing. Leveraging the power of **Java**, **Appium**, and **TestNG**, this framework is built to deliver robust, scalable, and reusable automation capabilities.

### Key Features:
- **Reusable Components**: The framework includes application-independent keyword components, enabling their reuse across multiple projects without rewriting code.
- **High Flexibility**: Easily adaptable for various iOS application brands with minimal configuration changes.
- **Time-Saving**: Eliminates the need to start automation from scratch, allowing teams to focus on application-specific functionalities.
- **Enhanced Debugging**: Detailed reporting and screenshot features provide actionable insights for quick issue resolution.

This framework is a perfect choice for teams looking to improve their testing efficiency and scalability in iOS environments.

---

## Getting Started

To set up and start using the framework, follow these steps:
1. Install the required dependencies (Java, Appium, IDE, etc.).
2. Configure the environment as per the platform-specific setup instructions.
3. Clone the repository and execute test cases to validate your automation setup.

---

## Prerequisites

To use the framework, ensure the following tools and dependencies are installed:

### Development Tools
- **Programming Language**: Java (JDK 8 or later)
- **Integrated Development Environment (IDE)**: IntelliJ IDEA (Community Edition) or Eclipse
- **Automation Tools**: Appium and TestNG

### Platform Requirements
- **macOS**: Necessary for iOS automation due to Xcode dependency.
- **Windows**: Not supported for iOS, but can be used for framework preparation.

---

## Environment Setup

### Setting Up Java

#### **For macOS**
1. **Install Java**:
    - Check the Java installation:
      ```bash  
      java -version  
      ```  
    - Install via Homebrew:
      ```bash  
      brew install --cask java  
      ```  
2. **Set Java Path**:
    - Add the following to your `.bash_profile` or `.zshrc`:
      ```bash  
      export JAVA_HOME=$(/usr/libexec/java_home)  
      export PATH=$JAVA_HOME/bin:$PATH  
      ```  
    - Apply changes:
      ```bash  
      source ~/.bash_profile  
      ```  

#### **For Windows**
1. **Install Java**:
    - Download the JDK from the [Oracle website](https://www.oracle.com/java/technologies/javase-jdk-downloads.html).
2. **Set Java Path**:
    - Add the `bin` folder of your JDK installation to the `Path` variable in `Environment Variables`.

---

### Installing IntelliJ IDEA

1. Download IntelliJ IDEA (Community Edition) from the [JetBrains website](https://www.jetbrains.com/idea/download/).
2. Install the software and set up a new Java project for the framework.

---

### Installing Appium and Dependencies

1. **Install Node.js**:  
   Download and install Node.js from [Node.js](https://nodejs.org/).
2. **Install Appium**:
   ```bash  
   npm install -g appium  
   ```  
3. **Appium Inspector**:
    - Launch Appium Inspector for testing and identifying UI elements:
      ```bash  
      appium inspector  
      ```  

---

### Setting Up macOS for iOS Automation

1. **Install Xcode**:  
   Download Xcode from the App Store or install via command line:
   ```bash  
   xcode-select --install  
   ```  
2. **Install Required Tools**:
    - **Carthage**:
      ```bash  
      brew install carthage  
      ```  
    - **iOS Deploy**:
      ```bash  
      brew install ios-deploy  
      ```  
    - **ideviceinstaller**:
      ```bash  
      brew install ideviceinstaller  
      ```  

3. **Configure Environment Variables**:  
   Add the following to `.bash_profile` or `.zshrc`:
   ```bash  
   export PATH=$PATH:/usr/local/bin  
   ```  

---

## Framework Structure

### Configurations
The framework supports three distinct environments:
1. **Local**: For testing locally on connected devices or simulators.
2. **Remote Branch**: For testing in a distributed environment.
3. **Master**: For stable production-like tests.

### Execution Workflow
1. **Clone the Repository**:
   ```bash  
   git clone <repository-url>  
   ```  
2. **Configure Test Modules**:  
   Set up the test modules using the provided template in Google Sheets or directly in the configuration files.
3. **Run Tests**:  
   Use the `SheetsQuickstart` utility to execute test cases.

---

## Features

### Screenshots
- Capture screenshots automatically during test execution using the `getScreenshot()` method.
- Screenshots are stored in the reports directory and embedded in the **Extent Reports** for detailed analysis.

### Reporting
- **HTML Reports**:
    - **setmore_date_time.html**: This report consolidates execution details, including TestNG outputs and logs.
    - **emailable-report.html**: A browser-compatible report for sharing execution results via email.

---

## Advantages

1. **Cross-Platform Testing**:  
   While focused on iOS, the framework can be adapted for Android with minimal modifications.

2. **Reusability**:  
   Modular components reduce repetitive development efforts.

3. **Comprehensive Debugging**:  
   With automated screenshots and detailed HTML reports, debugging is simplified.

4. **Scalability**:  
   Add new test cases and modules easily without disrupting existing configurations.

5. **CI/CD Ready**:  
   Can be integrated with Jenkins or other CI/CD tools for continuous testing.

---

## Conclusion

The **iOS Scheduling Automation Framework** provides a powerful, flexible, and reusable solution for testing mobile applications. By leveraging its modular structure, developers and testers can rapidly adapt it for various iOS applications, ensuring efficient, error-free automation.

Start your automation journey today and experience the benefits of a streamlined, professional testing framework.

Reach out to swapnil.girish@anywhere.co / sethuraman.sathappan@anywhere.co on AnyWhere App for any queries or support.

---  
