# ✈️ JustFares

JustFares is a travel booking platform inspired by **MakeMyTrip**, designed to provide users with an easy, intuitive, and reliable way to search, compare, and book travel services such as flights, hotels, and holiday packages.  
Built with **Java (Spring Boot)**, **PostgreSQL**, and **Thymeleaf**, JustFares is a full-stack web application focused on scalability and clean architecture.

---

## 🚀 Features

- **Flight Search & Booking** – Search flights by destination, date, and price range.
- **Hotel Search & Booking** – Browse hotels with filters for amenities, pricing, and ratings.
- **Holiday Packages** – Explore curated travel packages.
- **User Authentication** – Secure registration, login, and profile management.
- **Booking History** – View past bookings and upcoming trips.
- **Payment Integration** – Supports multiple payment methods (planned feature).
- **Responsive UI** – Optimized for desktop and mobile devices.
- **Admin Panel** – Manage bookings, users, and travel data (planned).

---

## 🗂 Folder Structure

JustFares/
├── backend/ # Java Spring Boot backend
│ ├── src/main/java/com/justfares/
│ │ ├── controller/ # REST & Thymeleaf controllers
│ │ ├── model/ # Entity classes (JPA models)
│ │ ├── repository/ # Spring Data JPA repositories
│ │ ├── service/ # Business logic services
│ │ └── JustFaresApplication.java # Main entry point
│ ├── src/main/resources/
│ │ ├── static/ # CSS, JS, images
│ │ ├── templates/ # Thymeleaf HTML templates
│ │ └── application.properties # DB config, server settings
│ └── pom.xml # Maven dependencies
│
├── frontend/ # HTML, CSS, JS (if separated)
│ ├── css/
│ ├── js/
│ └── img/
│
├── docs/ # Project documentation
├── README.md # Project overview (this file)
└── .gitignore


## ⚙️ Tech Stack

- **Backend:** Java 17, Spring Boot, Spring Data JPA
- **Frontend:** HTML, CSS, JavaScript, Thymeleaf
- **Database:** PostgreSQL
- **Build Tool:** Maven
- **Version Control:** Git + GitHub

---

## 📦 Installation & Setup

1. **Clone the repository**
```bash
git clone https://github.com/Amantiwarie/JustFares.git
cd JustFares




## ⚙️   Build and Run

mvn clean install
mvn spring-boot:run
