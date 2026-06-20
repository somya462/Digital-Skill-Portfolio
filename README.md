# 🌟 Digital Skill Portfolio Application 🌟

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/MySQL-00000F?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/UI-Java%20Swing-blueviolet?style=for-the-badge&logo=java&logoColor=white" alt="Swing" />
  <img src="https://img.shields.io/badge/Security-SQL%20Injection%20Protected-brightgreen?style=for-the-badge" alt="Security" />
</p>

---

## 🎀 Introduction

Welcome to the **Digital Skill Portfolio Application**! ✨ This ecosystem bridges the gap between desktop accessibility and relational backend storage. Built natively in Java, the application provides an interactive suite where different users can register unique profiles, securely manage their historical technical certificates, watch their core language skills dynamically upgrade, and download localized text portfolios seamlessly. 

---

## 🚀 Core Features & Highlights

```text
  ✨ FEATURES MAP ✨
  ├── 👤 Multi-Tenant Security ─── Single Workspace, Independent Accounts
  ├── 🎨 Graphical Interface  ─── Smooth Java Swing Windows & Panels
  ├── 💻 Lightweight Terminal  ─── High-speed Console Run Mode
  ├── ⚡ Real-Time Tracking   ─── Instant Automated Progress Updates
  └── 📂 Physical Export      ─── Dynamic .txt Portfolio Architectures


Absolute Profile Isolation: Built natively with relational mapping constraints. When multiple accounts are registered, every user's workspace profile, progress bars, and document files are strictly isolated.

Smart Progress Allocation: When a user registers a certificate text value (e.g., "Java Core" or "Advanced SQL"), the string parser matches key sub-elements and auto-boosts the corresponding core metric by +20%.

Clean Session State Management: Tracks context states via runtime processing memory safely, destroying window data objects upon logging out using precise frame disposal techniques.

SQL Injection Immunity: Protects against unauthorized validation skips by forcing explicit parameter bounds on every single query boundary using Java PreparedStatement interfaces.


📂 Project Directory Structure:

DigitalSkillPortfolio/
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar      📦 JDBC Native MySQL Driver Library
│
├── src/
│   ├── database_connection.java         🔒 Secure Connection Engine
│   ├── register.java                    📝 Console Registration Routine
│   ├── LoginGUI.java                    🔑 GUI Desktop Access Screen
│   ├── dashboard.java                   💻 Console Dashboard Processing System
│   └── DashboardGUI.java                🎨 GUI Desktop Dashboard Workspace
│
├── config.txt                           🔒 Git-Ignored Clear Password Token
└── README.md                            📄 Documentation Index


🛠️ Step-by-Step Installation & Execution Guide
🌸 Step 1: Clone and Prepare Environment
Make sure you have your local MySQL server running and a Java Development Kit (JDK) properly configured on your operating system paths.

🌸 Step 2: Set Up Local Credentials (Git-Safe)
To shield database credentials from being tracked publicly online, the connection utility uses a local file boundary.

Create a file named config.txt inside your root directory.

Put only your raw MySQL root database password inside it

🌸 Step 3: Compile the Source Files
Open your workspace terminal at the project root directory (DigitalSkillPortfolio/) and execute the structural compilation instruction:

For Windows (PowerShell / CMD):
javac -cp ".;lib/mysql-connector-j-9.7.0.jar" src/*.java

For macOS / Linux:
javac -cp ".:lib/mysql-connector-j-9.7.0.jar" src/*.java


🌸 Step 4: Run Your Preferred Mode
Launch the Interactive Desktop Interface (GUI):
java -cp "src;lib/mysql-connector-j-9.7.0.jar" LoginGUI

registering new candidates :
java -cp "src;lib/mysql-connector-j-9.7.0.jar" register
