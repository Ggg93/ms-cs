## About app

This project is the server-side component of a distributed monitoring system.

The system is designed for monitoring, administration, and reporting of controlled nodes in a distributed environment.

It provides centralized control over a network of agents deployed on remote machines, enabling continuous health monitoring, log collection, event tracking, alerting, and reporting.

## Architecture

### Central Server

The central server is responsible for:

- Managing all system configuration
- Controlling and coordinating agents
- Processing monitoring data from agents
- Managing users, roles, and permissions
- Handling events and alerts
- Scheduling tasks and actions for agents
- Generating and distributing reports

### Agent Nodes

Each remote node runs a lightweight agent application that:

- Executes monitoring tasks assigned by the central server
- Periodically checks configured application endpoints (e.g., health checks)
- Collects logs from specified directories
- Detects errors and anomalies in logs
- Sends collected data and execution results back to the central server

### Communication Flow

- Central server defines monitoring configuration (endpoints, tokens, log paths, schedules).
- Agents receive configuration and start monitoring assigned targets.
- Agents periodically: query endpoints, collect logs, analyze logs for errors
- Agents send results to the central server.
- Central server processes data and triggers events, alerts, or reports.

## Features

- User and Role Management
- Remote Agent Management
- System Configuration Management
- Event Management
- Subscription System (channel-based notification)
- Task Management
- Action Management
- Reporting System

## Notification Channels

The system supports multi-channel alerting:

- Email notifications
- Mobile application push notifications
- Telegram bot integration

Each user can configure notification preferences per event type.


## Versions

- 1.0.0: 05.05.2026. // Stable version

## License

This project is licensed under the terms of the Apache License 2.0.

## Dependencies and other resources

### Core Framework
- Spring Boot (Web, Security, Data JPA, AOP)

### Security & Authorization
- spring-boot-starter-oauth2-authorization-server
- spring-boot-starter-oauth2-resource-server
- spring-boot-starter-security

### Data & Validation
- spring-boot-starter-data-jpa
- spring-boot-starter-validation
- PostgreSQL (runtime driver)

### Communication & Integration
- spring-boot-starter-mail (Email notifications)
- telegrambots (Telegram bot integration)
- firebase-admin (Push notifications / mobile integration)
- Apache HttpClient 5 (HTTP communication with agents)

### Monitoring & Scheduling
- spring-boot-starter-actuator
- spring-retry (retry mechanisms for scheduled tasks)

### Reporting
- Apache POI (XLSX report generation)

### Admin & Observability
- spring-boot-admin-starter-client

### Testing
- spring-boot-starter-test
- spring-security-test

## Known issues

## Development plan

## Contributing
Contributions are welcome! Please open issues or submit pull requests.

## Contact
For questions or feedback, feel free to open an issue.