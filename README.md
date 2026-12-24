# CyberVidya Attendance Automation Bot

![UiPath](https://img.shields.io/badge/UiPath-RPA-orange)
![Automation](https://img.shields.io/badge/Automation-Attendance-blue)
![JSON](https://img.shields.io/badge/Data-JSON-green)

## Project Overview

CyberVidya Attendance Automation Bot is a Robotic Process Automation (RPA) project designed to automate attendance monitoring on the CyberVidya student portal. It aims to reduce repetitive manual attendance checks by retrieving attendance records, comparing them with previously stored data, and notifying students when changes are detected.

The project demonstrates the practical application of browser automation, data extraction, data comparison, exception handling, and notification workflows using UiPath.

## Objectives

- Automate repetitive attendance monitoring tasks.
- Retrieve subject-wise attendance from an authorized student account.
- Detect changes in attendance records.
- Reduce manual effort and improve attendance awareness.

## Key Features

- Automated portal login using authorized credentials.
- Subject-wise attendance data extraction.
- Local JSON-based attendance snapshot storage.
- Comparison of previous and current attendance records.
- Change-based notifications.
- Support for periodic execution through scheduling.
- Error handling for login, connectivity, and extraction failures.

These describe the intended workflow; verify which features are implemented in your repository before publishing.

## Technology Stack

| Technology | Purpose |
|---|---|
| UiPath Studio | RPA workflow development |
| UiPath Robot | Workflow execution |
| CyberVidya Portal | Attendance data source |
| Web browser | Portal interaction |
| JSON | Attendance snapshot storage |
| Email / Desktop notifications | Optional notification delivery |

## System Architecture

```mermaid
flowchart TD
    A[Start Automation] --> B[Login to CyberVidya]
    B --> C[Navigate to Attendance Dashboard]
    C --> D[Extract Attendance Records]
    D --> E[Load Previous Snapshot]
    E --> F{Attendance Changed?}
    F -->|Yes| G[Generate Notification]
    F -->|No| H[No Change Detected]
    G --> I[Save Current Snapshot]
    H --> I
    I --> J[End Workflow]
```

## How It Works

1. The bot launches the browser and opens the CyberVidya portal.
2. It logs in using authorized student credentials.
3. It navigates to the attendance dashboard and extracts attendance information.
4. The current records are compared with the previously saved JSON snapshot.
5. If a change is detected, the bot generates a notification.
6. The latest records are saved for subsequent comparisons.
7. On the first run, the bot creates an initial baseline if none exists.

## Example Output

Illustrative attendance change notification:

| Subject | Previous Attendance | Current Attendance | Change |
|---|---:|---:|---:|
| Machine Learning | 80% | 85% | +5 percentage points |
| Design and Analysis of Algorithms | 78% | 75% | -3 percentage points |

## Suggested Project Structure

```text
CyberVidya-Attendance-Automation/
├── Main.xaml
├── project.json
├── Data/
│   └── attendance.json
├── Screenshots/
├── .gitignore
└── README.md
```

The structure is illustrative; actual filenames may differ.

## Installation and Setup

### Prerequisites

- UiPath Studio and UiPath Robot
- Supported web browser with the UiPath browser extension enabled
- Valid CyberVidya student account
- Active internet connection

### Running the Project

1. Clone or download this repository from GitHub.
2. Open the UiPath project using its `project.json` file.
3. Restore required activity packages through UiPath Studio.
4. Configure the portal URL and secure credential retrieval in the workflow.
5. Verify browser selectors against the current CyberVidya interface.
6. Configure the attendance snapshot location and notification settings, if applicable.
7. Open the main workflow and click **Run**.
8. Verify the extracted attendance records and subsequent change detection.

## Security and Privacy

- Use the bot only with accounts you are authorized to access.
- Store credentials securely using a credential store rather than hardcoding them.
- Never commit passwords, tokens, or private attendance records to GitHub.
- Respect portal access policies and avoid bypassing CAPTCHA or authentication controls.
- Configure reasonable execution intervals to avoid excessive portal requests.

## Benefits

- Reduces repetitive manual work.
- Improves awareness of attendance changes.
- Demonstrates practical RPA and workflow design skills.
- Provides a foundation for automated student information monitoring.

## Future Enhancements

- Attendance shortage alerts based on a configurable threshold.
- Email and Microsoft Teams integration.
- Excel-based attendance reports.
- Attendance trend visualization.
- UiPath Orchestrator scheduling and centralized monitoring.
- Improved retry and exception handling mechanisms.

## Developer

**Tushar Shalot**  
MCA | KIET (Deemed to be University), Ghaziabad  
GitHub: [TusharShalot](https://github.com/TusharShalot)

## Disclaimer

This project is intended for educational purposes and authorized attendance monitoring. It is an independent automation project and is not an official CyberVidya product. It does not modify attendance records or mark attendance on behalf of students.
