# SPD Website - Politeknik Statistika STIS

This project is a **Web-based Information System for Satuan Penegak Disiplin (SPD)** at Politeknik Statistika STIS.  
The system was developed to support the management of student discipline records, making the process of recording, reporting, and monitoring disciplinary cases more structured, transparent, and efficient compared to manual processes.  

---

## ✨ Features
- User authentication & role-based access (admin, officer, etc.)  
- Management of student discipline cases (create, update, delete)  
- Case status tracking and notifications  
- Interactive dashboard for monitoring statistics  
- Relational database integration for secure data storage  

---

## 🛠️ Tech Stack
- **Backend**: Java Spring Framework (Spring Boot, Spring Data JPA)  
- **Database**: MySQL  
- **Frontend**: HTML, CSS, JavaScript (can be extended with frameworks)  
- **API**: RESTful API for flexibility and integration  
- **Architecture**: MVC (Model-View-Controller)  

---

## 🚀 Installation & Setup
1. Clone this repository:
   ```bash
   git clone https://github.com/your-username/spd-website.git
   cd spd-website
2. Configure the database in application.properties:
    ```bash
    spring.datasource.url=jdbc:mysql://localhost:3306/spd_db
    spring.datasource.username=root
    spring.datasource.password=yourpassword
3. Run the application
    ```bash
    ./mvnw spring-boot:run
4. Open the application on your browser
    ```bash
    http://localhost:8080
    
📂 Project Structure

    src/
    ├── main/
    │   ├── java/com/stis/spd
    │   │   ├── controller/
    │   │   ├── model/
    │   │   ├── repository/
    │   │   └── service/
    │   └── resources/
    │       ├── static/
    │       ├── templates/
    │       └── application.properties
    └── test/

📌 Future Improvements

- Email notifications for new or updated cases
- Role management for different user levels
- Data visualization with charts and graphs
- Integration with campus information systems

🤝 Contributing

Contributions are welcome! Please fork this repository and create a pull request for improvements or new features.
