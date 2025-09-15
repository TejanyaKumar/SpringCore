# SpringCore Project

A simple **Spring Core** project demonstrating basic concepts of the Spring Framework, including **Dependency Injection (DI)**, **Bean Management**, and **Collection Injection**.

---

## 📂 Project Structure

SpringCore/
│
├── src/main/java/com/
│ ├── Address.java # POJO for Address
│ ├── Employee.java # Employee class with Set and Map collections
│ ├── Student.java # Student class with nested Address bean
│ ├── Sim.java # Interface example
│ └── Test.java # Main class to run the Spring application
│
├── src/main/resources/
│ └── beans.xml # Spring configuration file
│
└── pom.xml # Maven configuration file
## 💡 Features

- **Dependency Injection**
  - Setter Injection
  - Constructor Injection
- **Collection Injection**
  - `Set` for skills
  - `Map` for hobbies
- **Nested Beans**
  - `Student` contains `Address` bean
- **Spring ApplicationContext**
  - Fetching beans from XML configuration

---

## ⚙️ Prerequisites

- Java 17+  
- Maven 3+  
- IDE (Eclipse, IntelliJ IDEA, VS Code)  
- Spring Framework 6.x  

---

## 🏃 How to Run

1. Clone the repository:

```bash
git clone https://github.com/TejanyaKumar/SpringCore.git
