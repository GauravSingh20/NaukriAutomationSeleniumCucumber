# Naukri Resume Automation

This project automates the process of updating the resume headline on [Naukri.com](https://www.naukri.com/) using Selenium WebDriver and Cucumber for behavior-driven development (BDD). The automation includes login, profile navigation, resume headline update, and automated screenshot capture for verification.

## Features
- Automated login to Naukri.com
- Smart profile navigation and resume headline updates
- Screenshot capture at each important step for verification
- Cucumber BDD implementation for better test readability
- Extent Reports integration for detailed HTML reports
- Automated cleanup with proper logout
- Cross-browser support with WebDriverManager

## Test Workflow
The automation follows this workflow:
1. Navigate to Naukri login page
2. Perform secure login with credentials
3. Navigate to profile section
4. Update resume headline
5. Verify the changes
6. Perform proper logout

## Environment Variables
This project uses environment variables to manage sensitive information. Create a `.env` file in the project root with:

```
NAUKRI_USERNAME=your_username_here
NAUKRI_PASSWORD=your_password_here
```

**Note:** The `.env` file is git-ignored for security.

## Project Structure
```
src/
├── test/
│   ├── java/
│   │   ├── StepDefinitions/
│   │   │   ├── Hooks.java         # Test setup and teardown
│   │   │   ├── TestRunner.java    # Cucumber test runner
│   │   │   └── UpdateResumeSteps.java
│   │   └── Utils/
│   │       ├── ExtentReportUtil.java   # Reporting utilities
│   │       └── ScreenshotUtil.java      # Screenshot capture
│   └── resources/
│       └── Features/
│           └── updateResume.feature     # BDD scenarios
```

## Prerequisites
- Java 8 or above
- Maven 3.6+
- Chrome/Firefox browser
- Internet connection
- Valid Naukri.com account

## Setup and Installation
1. **Clone the repository**
   ```sh
   git clone <repository-url>
   cd NaukriAutomation
   ```

2. **Configure environment**
   ```sh
   cp .env.example .env
   # Edit .env with your Naukri credentials
   ```

3. **Install dependencies**
   ```sh
   mvn clean install
   ```

4. **Run tests**
   ```sh
   mvn test
   ```

## Reports and Screenshots
After test execution, you can find:
- Cucumber HTML reports at `target/cucumber-reports.html`
- Extent Reports at `target/extent-report.html`
- Screenshots in the `screenshots/` directory with timestamps
  - Login attempts
  - Profile navigation
  - Headline updates
  - Verification steps

## Key Components
1. **Step Definitions (`UpdateResumeSteps.java`)**
   - Implements the BDD scenarios
   - Handles web interactions using Selenium
   - Integrates with utility classes

2. **Utils Package**
   - `ExtentReportUtil.java`: Generates detailed HTML reports
   - `ScreenshotUtil.java`: Captures and saves screenshots

3. **Hooks (`Hooks.java`)**
   - Manages test setup and teardown
   - Handles driver initialization
   - Ensures proper cleanup

## Troubleshooting
- Ensure Chrome/Firefox is updated to the latest version
- Check if credentials in `.env` are correct
- Verify internet connectivity
- Review screenshot timestamps for debugging

## Contributing
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request