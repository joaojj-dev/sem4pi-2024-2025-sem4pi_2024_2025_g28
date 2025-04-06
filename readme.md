# Project Shodrone

## 1. Description of the Project

Shodrone is a platform for managing drone shows, enabling the creation, validation and simulation of aerial figure sequences.
The system integrates different modules, including user authentication, client management, drone configuration and a simulation environment to ensure show safety.

## 2. Planning and Technical Documentation

[Planning and Technical Documentation](docs/readme.md)

## 3. How to Build

mvn clean install

## 4. How to Execute Tests

mvn test

## 5. How to Run

java -jar target/shodrone.jar

## 6. How to Install/Deploy into Another Machine (or Virtual Machine)

git clone https://github.com/Departamento-de-Engenharia-Informatica/sem4pi-2024-2025-sem4pi_2024_2025_g28.git
cd shodrone
mvn clean package
docker-compose up -d

## 7. How to Generate PlantUML Diagrams

To generate plantuml diagrams for documentation execute the script (for the moment, only for linux/unix/macos):

    ./generate-plantuml-diagrams.sh


