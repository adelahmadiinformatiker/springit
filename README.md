# Springit 🧵

A modern refresh of a classic Spring Boot learning project — built step-by-step based on an educational course by [Dan Vega](https://github.com/danvega/springit), and updated to align with current Java and Spring Boot standards (2025-ready).

---

## 🎯 Project Purpose

This repository reflects a real-world application developed during a technical internship as part of a Bachelor’s degree in **Technische Informatik**. Originally implemented in 2020 following Dan Vega’s widely used Spring Boot course, this project has been revisited and upgraded with modern tools and practices in 2025.

> This version is a faithful reconstruction of the original course project with minimal, version-motivated modifications — especially to ensure compatibility with Java 17 and Spring Boot 2.7.x.

---

## 🛠️ Technologies & Tools

| Technology      | Version    |
| --------------- | ---------- |
| Java            | 17 (LTS)   |
| Spring Boot     | 2.7.5      |
| Thymeleaf       | ✅         |
| Spring Data JPA | ✅         |
| MySQL           | 8.x        |
| Spring Security | Configured |
| Maven           | 3.8+       |

---

## 🔄 Modernization Overview

Key upgrades made to the original course codebase:

- ✅ Migrated from Java 8 → Java 17 (LTS)
- ✅ Replaced deprecated or incompatible APIs (e.g. date/time APIs, javax changes)
- ✅ Upgraded to latest compatible Spring Boot version
- ✅ Fixed compatibility issues related to JPA, Security & Devtools

---

## 📚 Based On: Dan Vega’s Course

This project follows the **Spring Boot Web App tutorial** taught by Dan Vega — a well-regarded educator and advocate in the Spring Boot community.

> Dan Vega's GitHub: [https://github.com/danvega](https://github.com/danvega)

All credit for the application structure, core design, and instructional flow goes to him.

---

## ⚙️ Setup Instructions

To run the project locally:

```bash
# Prerequisites
- Java 17
- MySQL running locally (with a database named `springit`)
- Maven installed (v3.8+)

# Run
git clone https://github.com/your-username/springit.git
cd springit
./mvnw spring-boot:run
```

📍 The app will be available at:
[http://localhost:8080](http://localhost:8080)

---

## 🧪 Features Implemented

- User Registration & Login (with password encryption)
- Voting mechanism on shared links
- RESTful backend with Thymeleaf UI
- Auditing (createdBy / createdDate) fully functional
- Custom authentication provider integrated

---

## 🚧 Known Limitations

This repository is **not intended as a production-ready application**. It mirrors an educational project and includes:

- No deployment pipeline
- No frontend JavaScript framework
- Minimal testing (by design)

---

## 📝 License & Usage

This project is intended for **educational and demonstration purposes** only.
Please respect the original license and course material authored by Dan Vega.

---

## 🙋‍♂️ Author & Maintainer

📌 **Adel Ahmadi**
Software Engineer | Java | Spring | AI & Web Technologies
[LinkedIn](https://www.linkedin.com/in/adel-ahmadi-informatiker/) · [GitHub](https://github.com/adelahmadiinformatiker-lang)

---

## 🌐 Deployment (Coming Soon)

This project is currently under active development and testing. The goal is to **deploy the application on AWS**, using services such as EC2, RDS, and potentially Elastic Beanstalk for streamlined management.

> A production-ready deployment plan will be shared here as soon as the application is stable and feature-complete.

✅ Stay tuned — this README will be updated with:

- Deployment architecture & diagrams
- Infrastructure setup details (AWS CLI / Terraform)
- CI/CD configuration (GitHub Actions / CodePipeline)
- Domain and SSL setup (via Route53 & ACM)

---
