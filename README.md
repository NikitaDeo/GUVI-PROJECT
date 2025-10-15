# Resource Allocation Manager

<div align="center">

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![MongoDB](https://img.shields.io/badge/MongoDB-6.0-green?style=for-the-badge&logo=mongodb)
![Maven](https://img.shields.io/badge/Maven-3.6+-blue?style=for-the-badge&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

A comprehensive Java-based console application for efficient management of organizational resources with full CRUD operations and MongoDB integration.

</div>

## 📖 Table of Contents
- [Overview](#-overview)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Quick Start](#-quick-start)
- [Installation](#-installation)
- [Usage](#-usage)
- [Project Structure](#-project-structure)
- [Database Schema](#-database-schema)
- [API Reference](#-api-reference)
- [Troubleshooting](#-troubleshooting)
- [Contributing](#-contributing)
- [License](#-license)

## 🎯 Overview

The **Resource Allocation Manager** is a robust console application built with Java and MongoDB that enables organizations to efficiently track, manage, and allocate their resources. The system provides a complete solution for resource management with intuitive CRUD operations and reliable data persistence.

## ✨ Features

| Feature | Description |
|---------|-------------|
| **🔍 View Resources** | Display all resources with detailed information |
| **➕ Add Resources** | Create new resource entries with validation |
| **✏️ Update Resources** | Modify existing resource information |
| **🗑️ Delete Resources** | Remove resources with confirmation |
| **💾 Data Persistence** | MongoDB integration for reliable storage |
| **🛡️ Error Handling** | Comprehensive validation and error management |
| **🎯 User-Friendly** | Intuitive console interface with emoji indicators |
| **⚡ Real-time Updates** | Immediate database synchronization |

## 🛠️ Technology Stack

- **Backend**: Java 21
- **Database**: MongoDB 6.0+
- **Build Tool**: Apache Maven 3.6+
- **Dependencies**: 
  - MongoDB Java Driver 4.11.1
  - MongoDB BSON 4.11.1
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code

## 🚀 Quick Start

### Prerequisites
- Java JDK 21 or later
- MongoDB Community Server
- Apache Maven 3.6+

### Run in 3 Steps:
```bash
# 1. Clone and setup project
git clone <repository-url>
cd ResourceAllocationManager

# 2. Build the project
mvn clean compile

# 3. Run the application
mvn exec:java -Dexec.mainClass="com.resourcemanager.Main"
