# 🚗 Spring Dependency Injection Example – Car & Engine

This is a simple Java project demonstrating **Dependency Injection (DI)** using the **Spring Framework (XML configuration)**.

The project models a basic relationship between a `Car` and an `Engine`, where the engine type is injected into the car using Spring IoC.

---

## 📌 Project Overview

- Uses **Spring Core (IoC Container)**
- Demonstrates **Constructor-based Dependency Injection**
- Configured using **XML (`ApplicationContext.xml`)**
- Simple console-based output

---

## 🧱 Project Structure
com.nit
│
├── main
│ └── CarMain.java
│
├── sbeans
│ ├── Car.java
│ └── Engine.java
│
└── config
└── ApplicationContext.xml


🧠 Concepts Covered
Inversion of Control (IoC)
Dependency Injection (DI)
Constructor Injection
Spring XML Configuration
Bean Creation & Wiring


💡 Future Improvements
Add Setter Injection example
Convert XML config → Java Config
Use annotations (@Component, @Autowired)
Add multiple engine types dynamically


📜 License

This project is for learning/demo purposes.
