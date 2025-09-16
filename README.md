# Spring Boot Microservices Example

This project demonstrates a simple **microservices architecture** using **Java 21, Spring Boot, Kafka, MySQL, and Redis**.  
It contains two microservices:

- **Booking Service** → Handles flight bookings, stores data in MySQL, and publishes booking events to Kafka.
- **Gate Assignment Service** → Consumes booking events from Kafka and assigns gates.

---

## 🚀 Tech Stack
- Java 21
- Spring Boot 3
- Gradle
- Apache Kafka
- MySQL 8
- Redis
- Docker & Docker Compose

---

## 📦 Setup & Run

### 1. Start Infrastructure (Kafka, MySQL, Redis, Zookeeper)
```bash
docker-compose up -d

cd booking-service
./gradlew bootRun

cd gate-assignment
./gradlew bootRun

```

### Create a booking
```bash
curl -X POST "http://localhost:8080/api/bookings?passengerName=John&flightNumber=KL123"

### Get all bookings
curl http://localhost:8080/api/bookings

### Search bookings by flight number
curl "http://localhost:8080/api/bookings/search?flightNumber=KL123"
```

## Kafka Testing
### List Kafka topics
```bash
docker exec -it springboot-microservices-example-kafka-1 kafka-topics --bootstrap-server localhost:9092 --list
```

### Read messages from booking.created topic
```bash
docker exec -it springboot-microservices-example-kafka-1 \
  kafka-console-consumer --bootstrap-server localhost:9092 \
  --topic booking.created --from-beginning
  
```  

## MySQL Testing

```bash
docker exec -it springboot-microservices-example-mysql-1 mysql -u root -p

USE bookingdb;
SELECT * FROM bookings;
