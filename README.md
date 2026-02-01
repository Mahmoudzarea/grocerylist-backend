<img width="844" height="967" alt="image" src="https://github.com/user-attachments/assets/dc3c60be-6d30-4d58-86cd-09698a00eb02" />

# GroceryList Backend (Spring Boot)

REST API for GroceryList application.

## Tech Stack
- Java 17 or higher
- Maven (or use the Maven Wrapper included)
- MySQL Server
- Git
- Spring Boot
- Spring Security
- Hibernate
- Liquibase
  

  

## Run
1-> git clone https://github.com/Mahmoudzarea/grocerylist-backend.git

2-> cd grocerylist-backend

3-> CREATE DATABASE test

4-> Configure Database Connection 
    (src/main/resources/application.properties) => spring.datasource.url=jdbc:mysql://localhost:3306/test
                                                   spring.datasource.username=root
                                                   spring.datasource.password=
                                                   
5-> Database Migration (Liquibase) => src/main/resources/db/changelog/db.changelog-master.yaml

6-> Run the Application  => mvnw.cmd spring-boot:run

7-> you will get the local server => http://localhost:8080 

8-> On startup, the application automatically creates (Admin  , user , roles ) this is handled by DataSeeder.java

admin credentials => (username:admin,password:admin123)
user credentials => (username:mahmoud,password:1234) 

* you can test the app using Postman or browser
* example  => try to access http://localhost:8080  you will get form login with admin credentials or user
* if admin try that http://localhost:8080/admin/items/approved you will get the approved items and so on
* if user try that http://localhost:8080/user/items/list you will get the approved also 

  






