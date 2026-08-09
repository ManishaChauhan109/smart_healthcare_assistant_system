# Hospital Management System - Microservices

A comprehensive HMS built with Spring Boot microservices architecture.

## Architecture

- **Service Registry**: Eureka Server (8761)
- **API Gateway**: Spring Cloud Gateway (8080)
- **Auth Service**: User Management & JWT (8081)
- **Billing Service**: Invoice Management (8082)
- **Pharmacy Service**: Prescriptions (8084)
- **Laboratory Service**: Lab Requests (8085)
- **AI Service**: Ollama Integration (8083)
- **Chat Service**: WebSocket Chat (8086)
- **Notification Service**: Kafka Consumer (8087)

## Prerequisites

- Java 17+
- Maven 3.8+
- Docker & Docker Compose
- Ollama (for AI features)

## Quick Start

### 1. Start Infrastructure
```bash
docker-compose up -d




cd frontend
npm install
npm run dev
